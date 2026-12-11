# CQRS

**Microservices › Data management** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.datamanagement.cqrs.CqrsDemo`

## Intent

Separate the model that changes data (commands) from the model that reads it (queries).

## Problem

A single model serving both writes and complex reads becomes a compromise for both, and with Database per Service the data a screen needs lives in several services.

## Solution

Handle commands in a write model that enforces invariants. Publish changes as events and maintain one or more read-optimised views (projections) from them, possibly in other databases.

## When to use it

- Read and write workloads differ a lot in shape or scale.
- Queries need data joined from several services.

## Trade-offs

- Read views are eventually consistent.
- More moving parts: projections, event handling, rebuilds.

## Related patterns

- Event Sourcing
- API Composition
- Transactional Outbox

## In practice

Axon Framework, read replicas fed by Kafka, Elasticsearch search views.

## The example in this module

_To be written in phase 2._ For now `CqrsDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/data-management/cqrs
```

```bash
./scripts/run.sh microservices/data-management/cqrs
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/data-management/cqrs compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/data-management/cqrs      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/cqrs
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/data-management/cqrs           # or .\scripts\k8s-run.ps1
```
