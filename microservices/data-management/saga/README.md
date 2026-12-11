# Saga

**Microservices › Data management** · Status: **Implemented** · Main class: `com.designpatterns.microservices.datamanagement.saga.SagaDemo`

## Intent

Maintain data consistency across services with a sequence of local transactions, each with a compensating
action, instead of one distributed transaction.

## Problem

With [Database per Service](../database-per-service/) a single business operation often changes data owned by
several services. Two-phase commit is unavailable (most brokers and NoSQL stores do not support it) or too fragile
(it blocks while a participant is down). Yet a failure halfway must not leave the system inconsistent.

## Solution

Split the operation into **steps**. Each step is a local transaction in one service. If a step fails, the saga
runs **compensating transactions** for the steps already done, in reverse order, so the system ends up as if the
operation never happened. Two styles of coordination exist:

| | Orchestration (this example) | Choreography |
|---|---|---|
| Who decides the next step | A central orchestrator | Each service, reacting to events |
| Visibility of the flow | One place, easy to read and monitor | Spread over services |
| Coupling | Orchestrator knows every participant | Services know each other's events |
| Good for | Longer flows, explicit state, recovery | Short flows with few participants |

### Step kinds: the pivot

Not every step can be undone. This example classifies each step:

- **Compensatable** — can be undone (release a reservation, delete a promoted artifact).
- **Pivot** — the point of no return. Once it succeeds the saga only goes forward.
  If its outcome is *unknown* (a timeout), it must be retried, never compensated: it may have committed.
- **Retriable** — after the pivot; must eventually succeed, so it is retried (now and by the recovery job) until it does.

### Failures are of two kinds

- `TransientFailure` — timeout, 503, connection reset. The outcome is **unknown**, so the step is retried with exponential backoff.
- `BusinessFailure` — a definitive "no" (failed scan, conflict). Retrying will not help, so the saga compensates (before the pivot).

## The example in this module

A catalog **publishes a new blueprint version** across six services:

| # | Step | Kind |
|---|---|---|
| 1 | `ReserveVersion` | Compensatable |
| 2 | `PromoteArtifact` | Compensatable |
| 3 | `SignArtifact` | Compensatable |
| 4 | `ActivateVersion` | **Pivot** |
| 5 | `IndexForSearch` | Retriable |
| 6 | `Distribute` | Retriable |

| Class | Role |
|---|---|
| [`Saga`](src/main/java/com/designpatterns/microservices/datamanagement/saga/Saga.java) | Core types: status, step kinds, failures, the `Step` contract and the persisted saga `Instance` (one row of a `saga_instance` table). |
| [`SagaOrchestrator`](src/main/java/com/designpatterns/microservices/datamanagement/saga/SagaOrchestrator.java) | Drives a saga forward, retries transient failures with backoff, compensates in reverse order (including the failed step, which may have left partial work), and `recover()`s sagas orphaned by a crash. Sagas that keep failing recovery are parked as `STUCK` for a human. |
| [`SagaRepository`](src/main/java/com/designpatterns/microservices/datamanagement/saga/SagaRepository.java) | Durable saga state with **optimistic locking** (compare-and-set on `lockVersion`) so two orchestrator pods can never both advance the same saga. In-memory stand-in for PostgreSQL. |
| [`PublishSteps`](src/main/java/com/designpatterns/microservices/datamanagement/saga/PublishSteps.java) | The publish saga definition: the six steps, in order, with their kinds. |
| [`Participants`](src/main/java/com/designpatterns/microservices/datamanagement/saga/Participants.java) | In-memory fakes of the participating services, with fault injection. Operations are **idempotent** per saga id, compensation never removes another saga's work, and a forward request arriving *after* its compensation is ignored. |
| [`SagaDemo`](src/main/java/com/designpatterns/microservices/datamanagement/saga/SagaDemo.java) | Runs the four scenarios below and checks the outcome of each. |

### Scenarios

1. **Happy path** — every step succeeds; the saga is `COMPLETED`.
2. **Signing rejected before the pivot** — a business failure at step 3; steps 3, 2, 1 are compensated and the saga is `COMPENSATED`.
3. **Search down after the pivot** — indexing keeps timing out; the saga stays `RUNNING` (the version remains published) and the recovery job later completes it.
4. **Pod dies between a step and saving progress** — the step ran but the saga row was not advanced; recovery re-runs the step (safe, because steps are idempotent) and completes the saga.

## Trade-offs

- Only eventual consistency: intermediate states are visible to other transactions (no isolation). Countermeasures
  include semantic locks (a `PENDING` status), commutative updates and re-reading values.
- Every step must be idempotent and every compensation must be designed and tested — a compensation is a new
  business action, not a rollback.
- The orchestrator's state must be durable and its messages must be published reliably (see
  [Transactional Outbox](../transactional-outbox/)) and consumed safely (see
  [Idempotent Consumer](../../communication/idempotent-consumer/)).

## Related patterns

- [Database per Service](../database-per-service/) — the reason sagas are needed.
- [Transactional Outbox](../transactional-outbox/) and [Idempotent Consumer](../../communication/idempotent-consumer/) — reliable messaging between steps.
- [Retry](../../resilience/retry/) — used for every step here.
- [Event Sourcing](../event-sourcing/) — an alternative way to store saga and entity state.
- [State](../../../oop/behavioral/state/) — the saga status is a small state machine.

## In practice

Temporal, Camunda/Zeebe, Axon Framework, Eventuate Tram Sagas, AWS Step Functions, or a hand-rolled orchestrator like this one.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/data-management/saga
```

```bash
./scripts/run.sh microservices/data-management/saga
```

or with Maven directly (also runs the scenarios as a JUnit test with `./mvnw -pl microservices/data-management/saga test`):

```bash
./mvnw -q -pl microservices/data-management/saga compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/data-management/saga      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/saga
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/data-management/saga           # or .\scripts\k8s-run.ps1
```
