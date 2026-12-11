# Sidecar

**Microservices › Cross-cutting concerns** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.crosscutting.sidecar.SidecarDemo`

## Intent

Deploy a helper component as a separate process or container alongside the service, sharing its lifecycle and network.

## Problem

Concerns like TLS, retries, log shipping and metrics are needed by every service, in every language, and re-implementing them in each is costly and inconsistent.

## Solution

Run a companion container in the same pod that provides the capability (proxy, agent, adapter). The service talks to it over localhost or shared volumes.

## When to use it

- Polyglot services that need the same infrastructure capabilities.
- Adding capabilities without changing service code.

## Trade-offs

- More containers and resources per instance; another hop for traffic.

## Related patterns

- Proxy
- Service Discovery
- Log Aggregation
- Distributed Tracing

## In practice

Envoy in Istio, Linkerd proxy, Fluent Bit sidecars, Dapr.

## The example in this module

_To be written in phase 2._ For now `SidecarDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/cross-cutting/sidecar
```

```bash
./scripts/run.sh microservices/cross-cutting/sidecar
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/cross-cutting/sidecar compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/cross-cutting/sidecar      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/sidecar
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/cross-cutting/sidecar           # or .\scripts\k8s-run.ps1
```
