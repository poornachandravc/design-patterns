# Decorator

**OOP › Structural** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.structural.decorator.DecoratorDemo`

## Intent

Attach additional responsibilities to an object dynamically by wrapping it in objects with the same interface.

## Problem

Adding behaviour (buffering, compression, logging, caching) through subclassing creates a subclass per combination and fixes the combination at compile time.

## Solution

A decorator implements the component interface, holds a component and adds its behaviour before or after delegating. Decorators can be stacked in any order.

## When to use it

- Responsibilities should be added to individual objects, at run time, in combinations.
- Extension by subclassing is impractical or impossible (final classes).

## Trade-offs

- Many small objects; stack order matters and can be hard to debug.
- Object identity checks break (the decorator is not the original).

## Related patterns

- Adapter (changes the interface)
- Proxy (controls access instead of adding behaviour)
- Composite
- Chain of Responsibility

## In the JDK and libraries

`java.io` streams (`new BufferedInputStream(new FileInputStream(f))`), `Collections.unmodifiableList(...)`.

## The example in this module

_To be written in phase 2._ For now `DecoratorDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/structural/decorator
```

```bash
./scripts/run.sh oop/structural/decorator
```

or with Maven directly:

```bash
./mvnw -q -pl oop/structural/decorator compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/structural/decorator      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/decorator
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/structural/decorator           # or .\scripts\k8s-run.ps1
```
