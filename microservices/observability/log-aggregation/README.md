# Log Aggregation

**Microservices › Observability** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.observability.logaggregation.LogAggregationDemo`

## Intent

Collect the logs of all service instances into one central, searchable store.

## Problem

Logs scattered across short-lived containers on many hosts are impossible to search, and they disappear when the container does.

## Solution

Services write structured logs to stdout including correlation ids. A collector ships them to a central store where they are indexed, searched and alerted on.

## When to use it

- Any system with more than a handful of instances.

## Trade-offs

- Volume and cost of storage; personal data in logs must be handled carefully.

## Related patterns

- Distributed Tracing
- Sidecar (log shippers)
- Health Check

## In practice

ELK/EFK stacks, Grafana Loki, Fluent Bit, cloud logging services.

## The example in this module

_To be written in phase 2._ For now `LogAggregationDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/observability/log-aggregation
```

```bash
./scripts/run.sh microservices/observability/log-aggregation
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/observability/log-aggregation compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/observability/log-aggregation      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/log-aggregation
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/observability/log-aggregation           # or .\scripts\k8s-run.ps1
```
