# Strangler Fig

**Microservices › Decomposition** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.decomposition.stranglerfig.StranglerFigDemo`

## Intent

Incrementally replace a legacy system by routing features one at a time to new services until the old system can be retired.

## Problem

Big-bang rewrites of a monolith are risky, long and rarely finish; the business cannot freeze features while the rewrite happens.

## Solution

Put a routing facade in front of the monolith. Implement new or extracted functionality in new services and move routes over gradually. The monolith shrinks until it can be switched off.

## When to use it

- Migrating a monolith to microservices while it stays in production.

## Trade-offs

- The facade and dual-running add operational overhead.
- Shared data between old and new must be synchronised during the migration.

## Related patterns

- API Gateway (often the routing facade)
- Anti-Corruption Layer
- Transactional Outbox / CDC (to sync data)

## In practice

Martin Fowler's *StranglerFigApplication*; gateway-based monolith migrations.

## The example in this module

_To be written in phase 2._ For now `StranglerFigDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/decomposition/strangler-fig
```

```bash
./scripts/run.sh microservices/decomposition/strangler-fig
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/decomposition/strangler-fig compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/decomposition/strangler-fig      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/strangler-fig
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/decomposition/strangler-fig           # or .\scripts\k8s-run.ps1
```
