# Decompose by Subdomain

**Microservices › Decomposition** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.decomposition.decomposebysubdomain.DecomposeBySubdomainDemo`

## Intent

Define services that correspond to Domain-Driven Design subdomains and bounded contexts.

## Problem

A single, enterprise-wide model of the domain becomes huge, contradictory and impossible to change safely.

## Solution

Classify the domain into core, supporting and generic subdomains. Model each bounded context separately, with its own ubiquitous language, and implement each as a service.

## When to use it

- The domain is complex and different parts use the same words for different things.
- You want to focus engineering effort on the core subdomain.

## Trade-offs

- DDD modelling takes time and domain-expert involvement.
- Context mapping between services must be maintained.

## Related patterns

- Decompose by Business Capability
- Anti-Corruption Layer
- Database per Service

## In practice

Eric Evans' *Domain-Driven Design*; context maps in large microservice estates.

## The example in this module

_To be written in phase 2._ For now `DecomposeBySubdomainDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/decomposition/decompose-by-subdomain
```

```bash
./scripts/run.sh microservices/decomposition/decompose-by-subdomain
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/decomposition/decompose-by-subdomain compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/decomposition/decompose-by-subdomain      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/decompose-by-subdomain
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/decomposition/decompose-by-subdomain           # or .\scripts\k8s-run.ps1
```
