# Factory Method

**OOP › Creational** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.creational.factorymethod.FactoryMethodDemo`

## Intent

Define an interface for creating an object, but let a subclass or a dedicated method decide which concrete class to instantiate.

## Problem

Code that calls `new ConcreteX()` is welded to that class. Supporting a new variant means hunting down and editing every place that creates one.

## Solution

Move creation behind a method that returns the abstract type. Subclasses override it (classic GoF), or a static factory method picks the implementation from its arguments.

## When to use it

- A class cannot anticipate which concrete type it must create.
- You want one place to decide, cache or pool the objects that get created.
- You want named constructors (`of`, `from`, `parse`) that are clearer than overloaded constructors.

## Trade-offs

- Classic subclass-based form can lead to parallel class hierarchies.
- Adds indirection that is not worth it when there is only ever one implementation.

## Related patterns

- Abstract Factory is often implemented with factory methods.
- Template Method frequently calls factory methods.

## In the JDK and libraries

`List.of(...)`, `Calendar.getInstance()`, `NumberFormat.getInstance()`, `Path.of(...)`.

## The example in this module

_To be written in phase 2._ For now `FactoryMethodDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/creational/factory-method
```

```bash
./scripts/run.sh oop/creational/factory-method
```

or with Maven directly:

```bash
./mvnw -q -pl oop/creational/factory-method compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/creational/factory-method      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/factory-method
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/creational/factory-method           # or .\scripts\k8s-run.ps1
```
