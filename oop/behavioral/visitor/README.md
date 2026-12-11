# Visitor

**OOP › Behavioral** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.behavioral.visitor.VisitorDemo`

## Intent

Represent an operation to be performed on the elements of an object structure without changing their classes.

## Problem

You keep adding unrelated operations (export, validate, price, render) to a stable class hierarchy, polluting it and touching every class each time.

## Solution

Each element has `accept(visitor)`, which calls back the visitor method for its own type (double dispatch). New operations become new visitors.

## When to use it

- The element hierarchy is stable but operations on it change often.

## Trade-offs

- Adding a new element type means changing every visitor.
- In modern Java, sealed interfaces with pattern-matching `switch` are often a simpler alternative.

## Related patterns

- Composite
- Interpreter
- Iterator

## In the JDK and libraries

`java.nio.file.FileVisitor`, `javax.lang.model.element.ElementVisitor`, compiler AST visitors.

## The example in this module

_To be written in phase 2._ For now `VisitorDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/behavioral/visitor
```

```bash
./scripts/run.sh oop/behavioral/visitor
```

or with Maven directly:

```bash
./mvnw -q -pl oop/behavioral/visitor compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/behavioral/visitor      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/visitor
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/behavioral/visitor           # or .\scripts\k8s-run.ps1
```
