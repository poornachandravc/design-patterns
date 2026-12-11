# Bulkhead

**Microservices › Resilience** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.resilience.bulkhead.BulkheadDemo`

## Intent

Isolate resources per dependency or workload so that one failing part cannot exhaust everything.

## Problem

With one shared thread or connection pool, a single slow dependency ties up all of it and unrelated requests fail too.

## Solution

Partition resources: separate thread pools, connection pools or semaphores per dependency or per client class, like watertight compartments in a ship.

## When to use it

- A service calls several dependencies with different reliability.
- Critical and non-critical workloads share a service.

## Trade-offs

- Pool sizing is hard; over-partitioning wastes resources.

## Related patterns

- Circuit Breaker
- Rate Limiter

## In practice

Resilience4j Bulkhead, per-tenant pools, Kubernetes resource quotas.

## The example in this module

_To be written in phase 2._ For now `BulkheadDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/resilience/bulkhead
```

```bash
./scripts/run.sh microservices/resilience/bulkhead
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/resilience/bulkhead compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/resilience/bulkhead      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/bulkhead
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/resilience/bulkhead           # or .\scripts\k8s-run.ps1
```
