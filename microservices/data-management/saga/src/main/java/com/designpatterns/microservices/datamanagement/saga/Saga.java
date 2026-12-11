package com.designpatterns.microservices.datamanagement.saga;

import java.time.Instant;
import java.util.UUID;

/** Core saga types: the durable state and the step contract. */
public final class Saga {
    private Saga() {}

    public enum Status { RUNNING, COMPENSATING, COMPLETED, COMPENSATED, STUCK }

    /** COMPENSATABLE steps can be undone, PIVOT is the point of no return, RETRIABLE must eventually succeed. */
    public enum Kind { COMPENSATABLE, PIVOT, RETRIABLE }

    public record PublishRequest(String blueprintId, String version, String artifactDigest) {
        public String key() { return blueprintId + ":" + version; }
    }

    /** A timeout, 503, lost connection: the outcome is UNKNOWN, so retrying is allowed. */
    public static final class TransientFailure extends RuntimeException {
        private static final long serialVersionUID = 1L;
        public TransientFailure(String message) { super(message); }
    }

    /** A definitive "no" (failed scan, invalid artifact): retrying will not help. */
    public static final class BusinessFailure extends RuntimeException {
        private static final long serialVersionUID = 1L;
        public BusinessFailure(String message) { super(message); }
    }

    public interface Step {
        String name();
        Kind kind();
        /** Must be idempotent for the same sagaId. */
        void execute(UUID sagaId, PublishRequest request);
        /** Must be idempotent, and safe even if execute never happened. */
        default void compensate(UUID sagaId, PublishRequest request) {}
    }

    /** One row in the saga_instance table. */
    public record Instance(UUID id, PublishRequest request, Status status, int currentStep,
                           int recoveryAttempts, String lastError, long lockVersion, Instant updatedAt) {

        public static Instance start(PublishRequest request) {
            return new Instance(UUID.randomUUID(), request, Status.RUNNING, 0, 0, null, 0, Instant.now());
        }

        Instance with(Status newStatus, int step, int attempts, String error) {
            return new Instance(id, request, newStatus, step, attempts, error, lockVersion, updatedAt);
        }

        public boolean finished() {
            return status == Status.COMPLETED || status == Status.COMPENSATED || status == Status.STUCK;
        }
    }
}
