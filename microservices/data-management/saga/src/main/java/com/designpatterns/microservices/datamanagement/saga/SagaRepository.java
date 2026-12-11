package com.designpatterns.microservices.datamanagement.saga;

import java.time.Instant;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public interface SagaRepository {
    Saga.Instance insert(Saga.Instance instance);

    /** Compare-and-set on lockVersion, so two orchestrator pods cannot both advance a saga. */
    Saga.Instance update(Saga.Instance instance);

    Saga.Instance get(UUID id);

    List<Saga.Instance> findUnfinished(Instant notUpdatedSince);

    /** In-memory stand-in for PostgreSQL so the demo runs without infrastructure. */
    final class InMemory implements SagaRepository {
        private final Map<UUID, Saga.Instance> rows = new ConcurrentHashMap<>();

        @Override
        public Saga.Instance insert(Saga.Instance instance) {
            rows.put(instance.id(), instance);
            return instance;
        }

        @Override
        public Saga.Instance update(Saga.Instance next) {
            return rows.compute(next.id(), (id, current) -> {
                if (current == null || current.lockVersion() != next.lockVersion()) {
                    throw new ConcurrentModificationException("saga " + id + " was changed by another worker");
                }
                return new Saga.Instance(id, next.request(), next.status(), next.currentStep(),
                        next.recoveryAttempts(), next.lastError(), next.lockVersion() + 1, Instant.now());
            });
        }

        @Override
        public Saga.Instance get(UUID id) { return rows.get(id); }

        @Override
        public List<Saga.Instance> findUnfinished(Instant notUpdatedSince) {
            return rows.values().stream()
                    .filter(s -> !s.finished() && s.updatedAt().isBefore(notUpdatedSince))
                    .toList();
        }
    }
}
