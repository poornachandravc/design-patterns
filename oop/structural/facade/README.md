# Facade

**OOP › Structural** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.structural.facade.FacadeDemo`

## Intent

Provide a unified, simpler interface to a set of interfaces in a subsystem.

## Problem

Clients must know and orchestrate many subsystem classes in the right order to do something common, which couples them tightly to the subsystem's internals.

## Solution

Introduce a facade class whose methods cover the common use cases and delegate to the subsystem. The subsystem stays available for advanced callers.

## When to use it

- You want a simple entry point to a complex subsystem.
- You want to layer a system and reduce coupling between layers.

## Trade-offs

- A facade can grow into a god object coupled to everything.

## Related patterns

- Adapter
- Mediator
- Singleton
- API Gateway (a facade over services)

## In the JDK and libraries

Spring `JdbcTemplate` over raw JDBC, `javax.faces.context.FacesContext`, SLF4J `LoggerFactory`.

## The example in this module

_To be written in phase 2._ For now `FacadeDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/structural/facade
```

```bash
./scripts/run.sh oop/structural/facade
```

or with Maven directly:

```bash
./mvnw -q -pl oop/structural/facade compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/structural/facade      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/facade
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/structural/facade           # or .\scripts\k8s-run.ps1
```
