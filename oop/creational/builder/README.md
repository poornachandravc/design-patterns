# Builder

**OOP › Creational** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.creational.builder.BuilderDemo`

## Intent

Separate the step-by-step construction of a complex object from its final representation.

## Problem

Objects with many optional fields lead to telescoping constructors or half-initialised mutable objects. It becomes impossible to tell which arguments are which, and to validate the whole object before it exists.

## Solution

A separate builder collects the parts through readable, fluent methods and validates them in `build()`, which returns a fully-formed (often immutable) object.

## When to use it

- A constructor would have more than a handful of parameters, many of them optional.
- The finished object should be immutable and validated as a whole.
- The same construction steps should produce different representations.

## Trade-offs

- More code than a constructor; duplicates the fields of the product.
- Mistakes (a missing required part) surface at `build()` rather than at compile time, unless you use a staged builder.

## Related patterns

- Abstract Factory (builds families at once, Builder builds one object step by step)
- Composite (builders often build trees)

## In the JDK and libraries

`StringBuilder`, `HttpRequest.newBuilder()`, `Stream.builder()`, `Locale.Builder`, Lombok `@Builder`.

## The example in this module

_To be written in phase 2._ For now `BuilderDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/creational/builder
```

```bash
./scripts/run.sh oop/creational/builder
```

or with Maven directly:

```bash
./mvnw -q -pl oop/creational/builder compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/creational/builder      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/builder
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/creational/builder           # or .\scripts\k8s-run.ps1
```
