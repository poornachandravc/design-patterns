# Database per Service

**Microservices › Data management** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.datamanagement.databaseperservice.DatabasePerServiceDemo`

## Intent

Keep each service's persistent data private to that service and accessible only through its API.

## Problem

A database shared by several services couples them at the schema level: one team's migration breaks another's service, and nobody can scale or choose storage independently.

## Solution

Each service owns its tables, schema or database server. Other services read and change that data only through the owning service's API or events.

## When to use it

- Services must be developed, deployed and scaled independently.
- Different services need different storage technologies.

## Trade-offs

- Queries and transactions spanning services become hard: they need API Composition, CQRS and Sagas.
- More databases to operate.

## Related patterns

- Saga
- API Composition
- CQRS
- Transactional Outbox

## In practice

Schema-per-service on one PostgreSQL cluster, or one managed database per service.

## The example in this module

_To be written in phase 2._ For now `DatabasePerServiceDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/data-management/database-per-service
```

```bash
./scripts/run.sh microservices/data-management/database-per-service
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/data-management/database-per-service compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/data-management/database-per-service      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/database-per-service
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/data-management/database-per-service           # or .\scripts\k8s-run.ps1
```
