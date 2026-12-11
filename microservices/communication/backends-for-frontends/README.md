# Backends for Frontends

**Microservices › Communication** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.communication.backendsforfrontends.BackendsForFrontendsDemo`

## Intent

Give each kind of client (web, mobile, partner API) its own gateway tailored to its needs.

## Problem

One general-purpose gateway has to serve clients with very different needs and release cycles, and becomes a contended compromise.

## Solution

Create one backend per client type, usually owned by that client's team, that shapes and aggregates data exactly as that client needs it.

## When to use it

- Clients differ significantly in the data and interactions they need.

## Trade-offs

- Duplication between BFFs; more deployables to run.

## Related patterns

- API Gateway
- API Composition

## In practice

Separate web and mobile gateways (popularised by SoundCloud).

## The example in this module

_To be written in phase 2._ For now `BackendsForFrontendsDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/communication/backends-for-frontends
```

```bash
./scripts/run.sh microservices/communication/backends-for-frontends
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/communication/backends-for-frontends compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/communication/backends-for-frontends      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/backends-for-frontends
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/communication/backends-for-frontends           # or .\scripts\k8s-run.ps1
```
