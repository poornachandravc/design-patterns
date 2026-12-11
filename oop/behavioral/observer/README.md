# Observer

**OOP › Behavioral** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.behavioral.observer.ObserverDemo`

## Intent

Define a one-to-many dependency so that when one object changes state, all its dependents are notified automatically.

## Problem

Several objects must react to changes in another, but the subject should not be hard-wired to know who they are or what they do.

## Solution

Observers subscribe to a subject; the subject keeps a list of them and notifies each one on change (push or pull of the new state).

## When to use it

- A change in one object requires updating an unknown number of others.
- Event-driven UIs and reactive pipelines.

## Trade-offs

- Notification order is unspecified; cascades of updates are hard to follow.
- Forgotten subscriptions leak memory (lapsed listener problem).

## Related patterns

- Mediator
- Publish/subscribe messaging (the distributed version)
- Event Sourcing

## In the JDK and libraries

`java.beans.PropertyChangeListener`, `java.util.concurrent.Flow` (reactive streams), Swing listeners.

## The example in this module

_To be written in phase 2._ For now `ObserverDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/behavioral/observer
```

```bash
./scripts/run.sh oop/behavioral/observer
```

or with Maven directly:

```bash
./mvnw -q -pl oop/behavioral/observer compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/behavioral/observer      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/observer
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/behavioral/observer           # or .\scripts\k8s-run.ps1
```
