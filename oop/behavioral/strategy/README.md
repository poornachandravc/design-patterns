# Strategy

**OOP › Behavioral** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.behavioral.strategy.StrategyDemo`

## Intent

Define a family of algorithms, encapsulate each one and make them interchangeable.

## Problem

A class hard-codes one algorithm (sorting, pricing, compression, routing) among several possible ones, so switching means editing it or subclassing it.

## Solution

Extract each algorithm behind a common interface and have the context hold one, chosen by the client or by configuration.

## When to use it

- Several variants of an algorithm, chosen at run time.
- Eliminating conditionals that select behaviour.

## Trade-offs

- Clients must know the strategies to choose one.
- In modern Java a lambda is often enough; a full class hierarchy can be overkill.

## Related patterns

- State
- Template Method (inheritance-based alternative)
- Bridge

## In the JDK and libraries

`java.util.Comparator`, `java.util.function` interfaces, `javax.crypto.Cipher` algorithms.

## The example in this module

_To be written in phase 2._ For now `StrategyDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/behavioral/strategy
```

```bash
./scripts/run.sh oop/behavioral/strategy
```

or with Maven directly:

```bash
./mvnw -q -pl oop/behavioral/strategy compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/behavioral/strategy      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/strategy
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/behavioral/strategy           # or .\scripts\k8s-run.ps1
```
