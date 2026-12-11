# Memento

**OOP › Behavioral** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.behavioral.memento.MementoDemo`

## Intent

Capture and externalise an object's internal state so it can be restored later, without breaking encapsulation.

## Problem

You need undo, checkpoints or rollback, but exposing an object's fields so that someone else can save them would break its encapsulation.

## Solution

The originator creates an opaque memento containing its state; a caretaker stores mementos and hands one back to restore, without being able to read it.

## When to use it

- Undo/redo, snapshots, transactional rollback of in-memory state.

## Trade-offs

- Snapshots can be memory-hungry; the caretaker must manage their lifetime.

## Related patterns

- Command (undo)
- Iterator
- Event Sourcing (the persistent, distributed take on state history)

## In the JDK and libraries

Editor undo stacks, `java.io.Serializable` snapshots, game save states.

## The example in this module

_To be written in phase 2._ For now `MementoDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/behavioral/memento
```

```bash
./scripts/run.sh oop/behavioral/memento
```

or with Maven directly:

```bash
./mvnw -q -pl oop/behavioral/memento compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/behavioral/memento      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/memento
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/behavioral/memento           # or .\scripts\k8s-run.ps1
```
