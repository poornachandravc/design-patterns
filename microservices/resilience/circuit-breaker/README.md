# Circuit Breaker

**Microservices › Resilience** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.resilience.circuitbreaker.CircuitBreakerDemo`

## Intent

Stop calling a dependency that keeps failing, fail fast for a while, then probe it carefully before resuming.

## Problem

When a dependency is down or slow, callers keep waiting on it, exhausting threads and connections and spreading the failure upstream.

## Solution

Wrap calls in a breaker that counts failures. Past a threshold it *opens* and rejects calls immediately (often with a fallback). After a timeout it goes *half-open* and lets trial calls through; success *closes* it again.

## When to use it

- Synchronous calls to remote services that can fail or hang.

## Trade-offs

- Thresholds and timeouts need tuning.
- Fallback behaviour must be designed per call.

## Related patterns

- Retry
- Bulkhead
- Rate Limiter
- Health Check

## In practice

Resilience4j, Istio/Envoy outlier detection, Polly (.NET).

## The example in this module

_To be written in phase 2._ For now `CircuitBreakerDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/resilience/circuit-breaker
```

```bash
./scripts/run.sh microservices/resilience/circuit-breaker
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/resilience/circuit-breaker compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/resilience/circuit-breaker      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/circuit-breaker
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/resilience/circuit-breaker           # or .\scripts\k8s-run.ps1
```
