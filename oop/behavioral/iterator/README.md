# Iterator

**OOP › Behavioral** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.behavioral.iterator.IteratorDemo`

## Intent

Access the elements of a collection sequentially without exposing its underlying representation.

## Problem

Clients need to traverse lists, trees and other structures in a uniform way, possibly with several traversals at once, without knowing how they are stored.

## Solution

Move traversal into a separate iterator object with `hasNext()`/`next()`. The collection hands out fresh iterators on request.

## When to use it

- Uniform traversal over different collection types.
- Several simultaneous traversals of one collection.

## Trade-offs

- Concurrent modification needs a policy (fail-fast, snapshot, weakly consistent).

## Related patterns

- Composite
- Factory Method (creates the iterator)
- Memento (iteration state)

## In the JDK and libraries

`java.util.Iterator`, `Spliterator`, the enhanced `for` loop, `java.util.Scanner`.

## The example in this module

_To be written in phase 2._ For now `IteratorDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/behavioral/iterator
```

```bash
./scripts/run.sh oop/behavioral/iterator
```

or with Maven directly:

```bash
./mvnw -q -pl oop/behavioral/iterator compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/behavioral/iterator      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/iterator
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/behavioral/iterator           # or .\scripts\k8s-run.ps1
```
