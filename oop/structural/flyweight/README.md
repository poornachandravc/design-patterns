# Flyweight

**OOP › Structural** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.structural.flyweight.FlyweightDemo`

## Intent

Use sharing to support large numbers of fine-grained objects efficiently.

## Problem

An application needs a huge number of similar objects (characters in a document, particles, map tiles) and keeping full state in each one exhausts memory.

## Solution

Split the state into *intrinsic* (shared, immutable, stored in the flyweight) and *extrinsic* (supplied by the caller). A factory hands out cached shared instances.

## When to use it

- Very large numbers of objects with mostly shared state.
- Object identity is not important to the application.

## Trade-offs

- Extra complexity and CPU cost to pass extrinsic state around.
- Shared objects must be immutable to be safe.

## Related patterns

- Composite (leaves are often flyweights)
- Factory Method (the flyweight factory)
- Singleton

## In the JDK and libraries

`Integer.valueOf(int)` cache (-128..127), `String.intern()`, `Boolean.valueOf(...)`.

## The example in this module

_To be written in phase 2._ For now `FlyweightDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/structural/flyweight
```

```bash
./scripts/run.sh oop/structural/flyweight
```

or with Maven directly:

```bash
./mvnw -q -pl oop/structural/flyweight compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/structural/flyweight      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/flyweight
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/structural/flyweight           # or .\scripts\k8s-run.ps1
```
