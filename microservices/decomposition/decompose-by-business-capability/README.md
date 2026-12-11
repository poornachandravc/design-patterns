# Decompose by Business Capability

**Microservices › Decomposition** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.decomposition.decomposebybusinesscapability.DecomposeByBusinessCapabilityDemo`

## Intent

Define services around what the business does (ordering, billing, shipping) rather than around technical layers.

## Problem

Splitting by technical layer (UI, logic, database) or by arbitrary size produces services that must change together and teams that step on each other.

## Solution

Identify the organisation's business capabilities, which are relatively stable over time, and give each one a service (or a small group of services) owned by one team.

## When to use it

- Designing the service boundaries of a new system.
- The organisation is (or will be) structured around business capabilities.

## Trade-offs

- Requires a solid understanding of the business.
- Concepts that span capabilities (Customer, Order) still need to be split between services.

## Related patterns

- Decompose by Subdomain
- Database per Service
- Conway's law / Team Topologies

## In practice

microservices.io capability maps; team-per-service organisations.

## The example in this module

_To be written in phase 2._ For now `DecomposeByBusinessCapabilityDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/decomposition/decompose-by-business-capability
```

```bash
./scripts/run.sh microservices/decomposition/decompose-by-business-capability
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/decomposition/decompose-by-business-capability compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/decomposition/decompose-by-business-capability      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/decompose-by-business-capability
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/decomposition/decompose-by-business-capability           # or .\scripts\k8s-run.ps1
```
