# Retry

**Microservices › Resilience** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.resilience.retry.RetryDemo`

## Intent

Automatically retry operations that fail for transient reasons, with backoff and a limit.

## Problem

Networks drop packets, services restart and databases fail over. Many failures disappear if you simply try again, but naive immediate retries cause retry storms.

## Solution

Retry only transient failures, only for idempotent operations, a bounded number of times, with exponential backoff and jitter. Give up and surface the error afterwards.

## When to use it

- Transient, self-correcting failures (timeouts, 503s, connection resets).

## Trade-offs

- Retries amplify load on a struggling service; combine with a Circuit Breaker.
- Non-idempotent operations can be duplicated.

## Related patterns

- Circuit Breaker
- Idempotent Consumer
- Saga (the saga module retries each step)

## In practice

Resilience4j Retry, Spring Retry, gRPC/Envoy retry policies.

## The example in this module

_To be written in phase 2._ For now `RetryDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/resilience/retry
```

```bash
./scripts/run.sh microservices/resilience/retry
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/resilience/retry compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/resilience/retry      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/retry
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/resilience/retry           # or .\scripts\k8s-run.ps1
```
