# Idempotent Consumer

**Microservices › Communication** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.communication.idempotentconsumer.IdempotentConsumerDemo`

## Intent

Make message handlers safe to run more than once for the same message.

## Problem

Brokers and outbox relays deliver at least once, so the same message can arrive twice and, for example, charge a customer twice.

## Solution

Give every message a unique id. Record processed ids in the consumer's database in the same transaction as the side effect, and skip messages that were already processed. Alternatively make the operation naturally idempotent.

## When to use it

- Any consumer behind at-least-once delivery: almost every messaging system.

## Trade-offs

- Storage for processed ids and a retention policy for it.

## Related patterns

- Transactional Outbox
- Saga
- Retry

## In practice

Processed-message tables, Kafka exactly-once semantics within Kafka, idempotency keys in payment APIs.

## The example in this module

_To be written in phase 2._ For now `IdempotentConsumerDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/communication/idempotent-consumer
```

```bash
./scripts/run.sh microservices/communication/idempotent-consumer
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/communication/idempotent-consumer compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/communication/idempotent-consumer      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/idempotent-consumer
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/communication/idempotent-consumer           # or .\scripts\k8s-run.ps1
```
