package com.designpatterns.microservices.datamanagement.saga;

import java.time.Duration;
import java.time.Instant;
import java.util.ConcurrentModificationException;
import java.util.List;

public final class SagaOrchestrator {
    private static final int MAX_TRIES = 3;
    private static final int MAX_RECOVERIES = 5;

    private final SagaRepository repository;
    private final List<Saga.Step> steps;
    private final Duration backoff;

    public SagaOrchestrator(SagaRepository repository, List<Saga.Step> steps, Duration backoff) {
        this.repository = repository;
        this.steps = List.copyOf(steps);
        this.backoff = backoff;
    }

    public Saga.Instance start(Saga.PublishRequest request) {
        return drive(repository.insert(Saga.Instance.start(request)));
    }

    /** Run on a schedule: picks up sagas orphaned by a crash or parked after retries. */
    public void recover(Instant staleBefore) {
        for (Saga.Instance saga : repository.findUnfinished(staleBefore)) {
            try {
                // Claim the row first; a competing pod fails this compare-and-set.
                Saga.Instance claimed = repository.update(saga.with(
                        saga.status(), saga.currentStep(), saga.recoveryAttempts() + 1, saga.lastError()));
                if (claimed.recoveryAttempts() > MAX_RECOVERIES) {
                    repository.update(claimed.with(Saga.Status.STUCK, claimed.currentStep(),
                            claimed.recoveryAttempts(), claimed.lastError()));
                    log(claimed, "STUCK: needs a human");
                } else {
                    drive(claimed);
                }
            } catch (ConcurrentModificationException ignored) {
                // Another worker owns it now.
            }
        }
    }

    private Saga.Instance drive(Saga.Instance saga) {
        return saga.status() == Saga.Status.COMPENSATING ? compensate(saga) : forward(saga);
    }

    private Saga.Instance forward(Saga.Instance saga) {
        while (saga.currentStep() < steps.size()) {
            Saga.Step step = steps.get(saga.currentStep());
            Saga.Instance current = saga;
            try {
                withRetry(() -> step.execute(current.id(), current.request()));
                log(saga, "done    " + step.name());
            } catch (RuntimeException failure) {
                log(saga, "failed  " + step.name() + " (" + failure.getMessage() + ")");
                boolean outcomeUnknown = !(failure instanceof Saga.BusinessFailure);
                // After the pivot we only go forward. A pivot that timed out (or threw anything unexpected) may have committed,
                // so it must be retried too, never compensated.
                if (step.kind() == Saga.Kind.RETRIABLE
                        || (step.kind() == Saga.Kind.PIVOT && outcomeUnknown)) {
                    return repository.update(saga.with(Saga.Status.RUNNING, saga.currentStep(),
                            saga.recoveryAttempts(), failure.getMessage()));
                }
                return compensate(repository.update(saga.with(Saga.Status.COMPENSATING,
                        saga.currentStep(), 0, failure.getMessage())));
            }
            saga = repository.update(saga.with(Saga.Status.RUNNING, saga.currentStep() + 1,
                    0, null));
        }
        return repository.update(saga.with(Saga.Status.COMPLETED, saga.currentStep(), 0, null));
    }

    /** Undo in reverse order, INCLUDING the failed step: a timeout may have left partial work. */
    private Saga.Instance compensate(Saga.Instance saga) {
        while (saga.currentStep() >= 0) {
            Saga.Step step = steps.get(saga.currentStep());
            Saga.Instance current = saga;
            try {
                withRetry(() -> step.compensate(current.id(), current.request()));
                log(saga, "undone  " + step.name());
            } catch (RuntimeException failure) {
                log(saga, "undo failed " + step.name() + ", will retry later");
                return repository.update(saga.with(Saga.Status.COMPENSATING, saga.currentStep(),
                        saga.recoveryAttempts(), failure.getMessage()));
            }
            saga = repository.update(saga.with(Saga.Status.COMPENSATING, saga.currentStep() - 1,
                    saga.recoveryAttempts(), saga.lastError()));
        }
        return repository.update(saga.with(Saga.Status.COMPENSATED, -1,
                saga.recoveryAttempts(), saga.lastError()));
    }

    private void withRetry(Runnable action) {
        for (int attempt = 1; ; attempt++) {
            try {
                action.run();
                return;
            } catch (Saga.TransientFailure e) {
                if (attempt == MAX_TRIES) throw e;
                pause(backoff.multipliedBy(1L << (attempt - 1)));
            }
        }
    }

    private static void pause(Duration d) {
        try {
            Thread.sleep(d.toMillis());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("interrupted", e);
        }
    }

    private static void log(Saga.Instance saga, String message) {
        System.out.println("  [" + saga.id().toString().substring(0, 8) + "] " + message);
    }
}
