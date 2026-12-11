# Adapter

**OOP › Structural** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.structural.adapter.AdapterDemo`

## Intent

Convert the interface of a class into another interface that clients expect.

## Problem

You need to use an existing class (legacy code, a third-party library) but its interface does not match the one your code is written against, and you cannot change either side.

## Solution

Write a wrapper that implements the target interface and translates each call into calls on the adapted object.

## When to use it

- Integrating a library or legacy component whose API does not fit.
- Making several incompatible classes usable through one interface.

## Trade-offs

- One more layer of indirection.
- Large interface mismatches make adapters grow into translation layers.

## Related patterns

- Bridge (designed up front, Adapter retrofitted)
- Decorator (same interface, more behaviour)
- Facade
- Anti-Corruption Layer (the microservices cousin)

## In the JDK and libraries

`Arrays.asList(...)`, `InputStreamReader` (bytes to chars), `Collections.enumeration(...)`.

## The example in this module

_To be written in phase 2._ For now `AdapterDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/structural/adapter
```

```bash
./scripts/run.sh oop/structural/adapter
```

or with Maven directly:

```bash
./mvnw -q -pl oop/structural/adapter compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/structural/adapter      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/adapter
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/structural/adapter           # or .\scripts\k8s-run.ps1
```
