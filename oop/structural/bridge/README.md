# Bridge

**OOP › Structural** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.structural.bridge.BridgeDemo`

## Intent

Decouple an abstraction from its implementation so that the two can vary independently.

## Problem

When a concept varies along two dimensions (shape x renderer, message x channel), inheritance produces a class for every combination and the hierarchy explodes.

## Solution

Split the dimensions into two hierarchies and let the abstraction hold a reference to an implementation object, delegating the platform-specific work to it.

## When to use it

- Both the abstraction and its implementation should be extensible by subclassing.
- You want to switch implementations at run time.

## Trade-offs

- More up-front design; overkill if there is only one dimension of change.

## Related patterns

- Adapter
- Strategy (similar structure, different intent)
- Abstract Factory (can create the implementation)

## In the JDK and libraries

JDBC (`DriverManager` API over vendor drivers), `java.util.logging` `Handler` + `Formatter`, SLF4J over logging backends.

## The example in this module

_To be written in phase 2._ For now `BridgeDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/structural/bridge
```

```bash
./scripts/run.sh oop/structural/bridge
```

or with Maven directly:

```bash
./mvnw -q -pl oop/structural/bridge compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/structural/bridge      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/bridge
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/structural/bridge           # or .\scripts\k8s-run.ps1
```
