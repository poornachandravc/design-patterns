# Singleton

**OOP › Creational** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.creational.singleton.SingletonDemo`

## Intent

Ensure a class has exactly one instance and provide a single, global point of access to it.

## Problem

Some objects must be shared by the whole process: a configuration registry, a connection pool, a metrics registry. Creating several copies wastes resources or, worse, lets them disagree.

## Solution

Make the constructor private and expose the one instance through a static accessor. In Java prefer an `enum` with a single constant, or the lazy *holder idiom*, both of which are thread-safe without explicit locking.

## When to use it

- Exactly one instance must exist and be reachable from many places.
- The instance is expensive and should be created lazily, once.

## Trade-offs

- It is global state in disguise: hidden dependencies and hard-to-isolate tests.
- Naive lazy initialisation is not thread-safe (double-checked locking needs `volatile`).
- Usually better expressed as a singleton *scope* in a DI container than as a class that enforces it.

## Related patterns

- Abstract Factory, Builder and Facade objects are often singletons.

## In the JDK and libraries

`Runtime.getRuntime()`, `java.awt.Desktop.getDesktop()`, Spring beans (singleton scope).

## The example in this module

_To be written in phase 2._ For now `SingletonDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/creational/singleton
```

```bash
./scripts/run.sh oop/creational/singleton
```

or with Maven directly:

```bash
./mvnw -q -pl oop/creational/singleton compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/creational/singleton      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/singleton
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/creational/singleton           # or .\scripts\k8s-run.ps1
```
