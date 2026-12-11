# Composite

**OOP › Structural** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.structural.composite.CompositeDemo`

## Intent

Compose objects into tree structures and let clients treat individual objects and compositions uniformly.

## Problem

Part-whole hierarchies (files and folders, UI containers, organisation charts) force clients to check whether they hold a leaf or a container before doing anything.

## Solution

Leaves and containers implement the same component interface; containers forward operations to their children recursively.

## When to use it

- You need to represent part-whole hierarchies.
- Clients should ignore the difference between a single object and a group.

## Trade-offs

- Makes it hard to restrict which components a container may hold.
- A uniform interface can force leaves to implement child-management methods that make no sense for them.

## Related patterns

- Iterator and Visitor (to walk / operate on the tree)
- Decorator
- Builder

## In the JDK and libraries

`java.awt.Container`/`Component`, `javax.swing.JComponent`, file-system trees.

## The example in this module

_To be written in phase 2._ For now `CompositeDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/structural/composite
```

```bash
./scripts/run.sh oop/structural/composite
```

or with Maven directly:

```bash
./mvnw -q -pl oop/structural/composite compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/structural/composite      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/composite
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/structural/composite           # or .\scripts\k8s-run.ps1
```
