# Distributed Tracing

**Microservices › Observability** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.observability.distributedtracing.DistributedTracingDemo`

## Intent

Follow a single request as it flows through many services by propagating a trace id and recording timed spans.

## Problem

When one user request touches ten services, logs and metrics per service cannot tell you where the time went or which call failed.

## Solution

Assign a trace id at the edge, propagate it (and the parent span id) in every call and message, and have each service report spans to a tracing backend that assembles the whole tree.

## When to use it

- Diagnosing latency and errors across service boundaries.

## Trade-offs

- Instrumentation effort and overhead; sampling decisions affect what you can see.

## Related patterns

- Log Aggregation
- API Gateway (starts traces)
- Sidecar (can emit spans)

## In practice

OpenTelemetry, Jaeger, Zipkin, W3C Trace Context.

## The example in this module

_To be written in phase 2._ For now `DistributedTracingDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/observability/distributed-tracing
```

```bash
./scripts/run.sh microservices/observability/distributed-tracing
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/observability/distributed-tracing compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/observability/distributed-tracing      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/distributed-tracing
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/observability/distributed-tracing           # or .\scripts\k8s-run.ps1
```
