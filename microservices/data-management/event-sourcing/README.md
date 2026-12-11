# Event Sourcing

**Microservices › Data management** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.datamanagement.eventsourcing.EventSourcingDemo`

## Intent

Persist an entity as the sequence of events that changed it, and rebuild its current state by replaying them.

## Problem

Storing only the current state loses history, and updating state *and* publishing an event about it reliably is a dual-write problem.

## Solution

Append domain events to an event store as the single source of truth. Current state is a fold over the events; snapshots speed up loading; other services subscribe to the stream.

## When to use it

- A full audit trail is required.
- Reliable event publishing is needed (events are the state).
- Temporal queries: what did this look like last Tuesday?

## Trade-offs

- Event schemas live forever and must be versioned.
- Querying requires CQRS projections.
- A steep learning curve.

## Related patterns

- CQRS
- Saga
- Memento

## In practice

EventStoreDB, Axon Server, Kafka as an event log.

## The example in this module

_To be written in phase 2._ For now `EventSourcingDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/data-management/event-sourcing
```

```bash
./scripts/run.sh microservices/data-management/event-sourcing
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/data-management/event-sourcing compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/data-management/event-sourcing      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/event-sourcing
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/data-management/event-sourcing           # or .\scripts\k8s-run.ps1
```
