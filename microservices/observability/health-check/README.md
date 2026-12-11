# Health Check API

**Microservices › Observability** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.observability.healthcheck.HealthCheckDemo`

## Intent

Expose an endpoint that reports whether a service instance is alive and ready to handle requests.

## Problem

A process can be running but unable to serve (database unreachable, still warming up). Orchestrators and load balancers need to know so they can route around it or restart it.

## Solution

Provide liveness (restart me if this fails) and readiness (send me traffic only if this passes) endpoints that check the instance and its critical dependencies.

## When to use it

- Every service run by an orchestrator or behind a load balancer.

## Trade-offs

- Checks that are too deep cause cascading restarts; checks that are too shallow miss real problems.

## Related patterns

- Service Discovery
- Circuit Breaker

## In practice

Spring Boot Actuator, Kubernetes liveness/readiness/startup probes.

## The example in this module

_To be written in phase 2._ For now `HealthCheckDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/observability/health-check
```

```bash
./scripts/run.sh microservices/observability/health-check
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/observability/health-check compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/observability/health-check      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/health-check
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/observability/health-check           # or .\scripts\k8s-run.ps1
```
