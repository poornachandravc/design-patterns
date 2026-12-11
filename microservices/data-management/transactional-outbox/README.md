# Transactional Outbox

**Microservices › Data management** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.datamanagement.transactionaloutbox.TransactionalOutboxDemo`

## Intent

Update the database and publish a message atomically by writing the message to an outbox table in the same local transaction.

## Problem

Writing to the database and then sending to a broker is a dual write: a crash in between either loses the message or publishes one for a change that rolled back.

## Solution

Insert the outgoing message into an `outbox` table in the same transaction as the business change. A separate relay (polling or change-data-capture) publishes outbox rows to the broker and marks them sent.

## When to use it

- A service must update its data and emit an event or command reliably.

## Trade-offs

- Messages may be published more than once, so consumers must be idempotent.
- An extra relay process to run and monitor.

## Related patterns

- Idempotent Consumer
- Saga
- Event Sourcing

## In practice

Debezium outbox event router, Spring Modulith event publication registry.

## The example in this module

_To be written in phase 2._ For now `TransactionalOutboxDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/data-management/transactional-outbox
```

```bash
./scripts/run.sh microservices/data-management/transactional-outbox
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/data-management/transactional-outbox compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/data-management/transactional-outbox      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/transactional-outbox
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/data-management/transactional-outbox           # or .\scripts\k8s-run.ps1
```
