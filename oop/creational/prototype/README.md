# Prototype

**OOP › Creational** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.creational.prototype.PrototypeDemo`

## Intent

Create new objects by copying an existing, pre-configured instance.

## Problem

Creating an object from scratch is expensive (loading, parsing, heavy configuration), or the exact class is only known at run time, and the client should not depend on it.

## Solution

Objects expose a copy operation. Clients clone a prototype (possibly looked up in a registry) and tweak the copy instead of constructing a new one.

## When to use it

- Creating an instance is costly and many similar instances are needed.
- The classes to instantiate are chosen at run time.

## Trade-offs

- Deep versus shallow copy must be decided and implemented carefully.
- `Cloneable`/`Object.clone()` is widely considered broken in Java; prefer copy constructors or explicit `copy()` methods.

## Related patterns

- Abstract Factory can store prototypes and clone them
- Memento

## In the JDK and libraries

`Object.clone()`, copy constructors such as `new ArrayList<>(other)`, Spring prototype scope.

## The example in this module

_To be written in phase 2._ For now `PrototypeDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/creational/prototype
```

```bash
./scripts/run.sh oop/creational/prototype
```

or with Maven directly:

```bash
./mvnw -q -pl oop/creational/prototype compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/creational/prototype      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/prototype
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/creational/prototype           # or .\scripts\k8s-run.ps1
```
