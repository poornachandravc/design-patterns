# Service Discovery

**Microservices › Communication** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.communication.servicediscovery.ServiceDiscoveryDemo`

## Intent

Let clients find the current network locations of service instances that start, stop and move dynamically.

## Problem

In containers and the cloud, instance addresses change constantly; hard-coded hosts and ports break.

## Solution

Instances register with a service registry (or the platform does it for them). Clients query the registry (client-side discovery) or go through a router/load balancer that does (server-side discovery). Health checks remove dead instances.

## When to use it

- Any deployment where instances are created and destroyed dynamically.

## Trade-offs

- The registry is critical infrastructure and must be highly available.
- Client-side discovery needs a library per language.

## Related patterns

- Health Check
- API Gateway
- Sidecar

## In practice

Kubernetes Services and DNS, Consul, Netflix Eureka.

## The example in this module

_To be written in phase 2._ For now `ServiceDiscoveryDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/communication/service-discovery
```

```bash
./scripts/run.sh microservices/communication/service-discovery
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/communication/service-discovery compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/communication/service-discovery      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/service-discovery
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/communication/service-discovery           # or .\scripts\k8s-run.ps1
```
