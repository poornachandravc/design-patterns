package com.designpatterns.microservices.datamanagement.saga;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public final class SagaDemo {
    private static final Duration BACKOFF = Duration.ofMillis(10);

    public static void main(String[] args) {
        happyPath();
        scanRejected();
        searchDownAfterPivot();
        crashBetweenStepAndSave();
        System.out.println("\nAll scenarios passed.");
    }

    private record World(Participants.Faults faults, PublishSteps.Services services,
                         SagaRepository repository, SagaOrchestrator orchestrator) {
        static World create() {
            var faults = new Participants.Faults();
            var services = PublishSteps.Services.inMemory(faults);
            var repository = new SagaRepository.InMemory();
            return new World(faults, services, repository,
                    new SagaOrchestrator(repository, PublishSteps.of(services), BACKOFF));
        }
    }

    private static final Saga.PublishRequest REQUEST =
            new Saga.PublishRequest("postgres-ha", "2.1.0", "sha256:abc123");

    private static void happyPath() {
        title("1. Happy path");
        var w = World.create();
        var result = w.orchestrator().start(REQUEST);
        check(result.status() == Saga.Status.COMPLETED);
        check(w.services().distribution().exists(REQUEST.key()));
    }

    private static void scanRejected() {
        title("2. Signing is rejected before the pivot -> compensate");
        var w = World.create();
        w.faults().reject("sign");
        var result = w.orchestrator().start(REQUEST);
        check(result.status() == Saga.Status.COMPENSATED);
        check(!w.services().reservation().exists(REQUEST.key()));
        check(!w.services().artifact().exists(REQUEST.key()));
    }

    private static void searchDownAfterPivot() {
        title("3. Search is down after the pivot -> keep going forward");
        var w = World.create();
        w.faults().failTimes("index", 4); // more than one round of retries
        var result = w.orchestrator().start(REQUEST);
        check(result.status() == Saga.Status.RUNNING);
        check(w.services().activation().exists(REQUEST.key())); // stays published
        System.out.println("  ...recovery job runs");
        w.orchestrator().recover(Instant.now().plusSeconds(1));
        check(w.repository().get(result.id()).status() == Saga.Status.COMPLETED);
    }

    private static void crashBetweenStepAndSave() {
        title("4. Pod dies after a step ran but before progress was saved");
        var w = World.create();
        var steps = new ArrayList<>(PublishSteps.of(w.services()));
        steps.set(1, crashingOnce(steps.get(1)));
        var orchestrator = new SagaOrchestrator(w.repository(), List.copyOf(steps), BACKOFF);
        try {
            orchestrator.start(REQUEST);
        } catch (SimulatedCrash e) {
            System.out.println("  *** crash ***  ...a new pod runs recovery");
        }
        var saga = w.repository().findUnfinished(Instant.now().plusSeconds(1)).get(0);
        orchestrator.recover(Instant.now().plusSeconds(1));
        check(w.repository().get(saga.id()).status() == Saga.Status.COMPLETED);
    }

    private static final class SimulatedCrash extends Error {
        private static final long serialVersionUID = 1L;
    }

    private static Saga.Step crashingOnce(Saga.Step real) {
        return new Saga.Step() {
            private boolean crashed;
            @Override public String name() { return real.name(); }
            @Override public Saga.Kind kind() { return real.kind(); }
            @Override public void execute(UUID id, Saga.PublishRequest r) {
                real.execute(id, r);
                if (!crashed) { crashed = true; throw new SimulatedCrash(); }
            }
            @Override public void compensate(UUID id, Saga.PublishRequest r) { real.compensate(id, r); }
        };
    }

    private static void title(String text) { System.out.println("\n" + text); }

    private static void check(boolean condition) {
        if (!condition) throw new AssertionError("scenario failed");
    }
}
