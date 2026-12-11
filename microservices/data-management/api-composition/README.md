# API Composition

**Microservices › Data management** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.datamanagement.apicomposition.ApiCompositionDemo`

## Intent

Implement a query that needs data from several services by calling them and joining the results in memory.

## Problem

With Database per Service there is no single database to `JOIN` across, yet clients need combined views.

## Solution

A composer (often the API gateway or a dedicated service) calls the owning services, ideally in parallel, and combines their responses.

## When to use it

- Simple queries over a few services with small result sets.

## Trade-offs

- Inefficient for large joins; availability drops with each service involved.
- No transactional consistency across the responses.

## Related patterns

- API Gateway
- CQRS (the alternative for heavy queries)
- Backends for Frontends

## In practice

GraphQL federation, gateway aggregation endpoints.

## The example in this module

_To be written in phase 2._ For now `ApiCompositionDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/data-management/api-composition
```

```bash
./scripts/run.sh microservices/data-management/api-composition
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/data-management/api-composition compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/data-management/api-composition      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/api-composition
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/data-management/api-composition           # or .\scripts\k8s-run.ps1
```
