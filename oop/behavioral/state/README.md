# State

**OOP › Behavioral** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.behavioral.state.StateDemo`

## Intent

Let an object change its behaviour when its internal state changes; it appears to change its class.

## Problem

Methods full of `switch (status)` or `if` chains on the current state are hard to read and every new state touches every method.

## Solution

Represent each state as an object implementing a common interface. The context delegates to its current state object, and states decide transitions.

## When to use it

- Behaviour depends heavily on state and there are many states and transitions.
- Modelling lifecycles: orders, documents, connections, workflows.

## Trade-offs

- Many small classes; overkill for two or three simple states.

## Related patterns

- Strategy (same structure, but clients choose it)
- Flyweight (shared state objects)
- Singleton

## In the JDK and libraries

TCP connection states, order lifecycles, Spring State Machine, the saga status in this repo.

## The example in this module

_To be written in phase 2._ For now `StateDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/behavioral/state
```

```bash
./scripts/run.sh oop/behavioral/state
```

or with Maven directly:

```bash
./mvnw -q -pl oop/behavioral/state compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/behavioral/state      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/state
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/behavioral/state           # or .\scripts\k8s-run.ps1
```
