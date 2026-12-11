# Mediator

**OOP › Behavioral** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.behavioral.mediator.MediatorDemo`

## Intent

Define an object that encapsulates how a set of objects interact, so they do not refer to each other directly.

## Problem

When many components talk to each other directly, every change ripples through a web of dependencies and the components cannot be reused independently.

## Solution

Components only talk to a mediator, which contains the coordination logic and forwards events to the right colleagues.

## When to use it

- A set of objects communicate in well-defined but complex ways.
- Reusing a component is hard because it refers to many others.

## Trade-offs

- The mediator can become a god object that knows too much.

## Related patterns

- Facade (simplifies, but one-directional)
- Observer (often used to implement mediator notifications)

## In the JDK and libraries

Dialog controllers coordinating widgets, MVC controllers, in-process event buses, air-traffic control.

## The example in this module

_To be written in phase 2._ For now `MediatorDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/behavioral/mediator
```

```bash
./scripts/run.sh oop/behavioral/mediator
```

or with Maven directly:

```bash
./mvnw -q -pl oop/behavioral/mediator compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/behavioral/mediator      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/mediator
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/behavioral/mediator           # or .\scripts\k8s-run.ps1
```
