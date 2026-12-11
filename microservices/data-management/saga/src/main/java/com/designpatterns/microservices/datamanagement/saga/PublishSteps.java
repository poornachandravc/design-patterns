package com.designpatterns.microservices.datamanagement.saga;

import java.util.List;
import java.util.UUID;
import java.util.function.BiConsumer;

/** The "publish blueprint version" saga, in execution order. */
public final class PublishSteps {
    private PublishSteps() {}

    public record Services(Participants.Resource reservation, Participants.Resource artifact,
                           Participants.Resource signature, Participants.Resource activation,
                           Participants.Resource searchIndex, Participants.Resource distribution) {

        public static Services inMemory(Participants.Faults faults) {
            return new Services(
                    new Participants.Resource("reserve", faults),
                    new Participants.Resource("artifact", faults),
                    new Participants.Resource("sign", faults),
                    new Participants.Resource("activate", faults),
                    new Participants.Resource("index", faults),
                    new Participants.Resource("distribute", faults));
        }
    }

    public static List<Saga.Step> of(Services s) {
        return List.of(
                step("ReserveVersion", Saga.Kind.COMPENSATABLE, s.reservation()),
                step("PromoteArtifact", Saga.Kind.COMPENSATABLE, s.artifact()),
                step("SignArtifact", Saga.Kind.COMPENSATABLE, s.signature()),
                step("ActivateVersion", Saga.Kind.PIVOT, s.activation()),
                step("IndexForSearch", Saga.Kind.RETRIABLE, s.searchIndex()),
                step("Distribute", Saga.Kind.RETRIABLE, s.distribution()));
    }

    private static Saga.Step step(String name, Saga.Kind kind, Participants.Resource resource) {
        BiConsumer<UUID, Saga.PublishRequest> undo = kind == Saga.Kind.COMPENSATABLE
                ? (id, r) -> resource.revert(id, r.key())
                : (id, r) -> {};
        return new Saga.Step() {
            @Override public String name() { return name; }
            @Override public Saga.Kind kind() { return kind; }
            @Override public void execute(UUID id, Saga.PublishRequest r) { resource.apply(id, r.key()); }
            @Override public void compensate(UUID id, Saga.PublishRequest r) { undo.accept(id, r); }
        };
    }
}
