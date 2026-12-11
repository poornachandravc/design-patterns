# Command

**OOP › Behavioral** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.behavioral.command.CommandDemo`

## Intent

Encapsulate a request as an object, so you can parameterise, queue, log and undo operations.

## Problem

The code that triggers an action (a button, a scheduler, a message consumer) should not be coupled to the code that performs it, and some actions must be queued, retried or undone.

## Solution

Turn each action into an object with an `execute()` (and optionally `undo()`) method. Invokers store and run commands without knowing what they do.

## When to use it

- Undo/redo, macro recording, job queues and transactional operations.
- Decoupling UI or messaging code from business operations.

## Trade-offs

- One class (or lambda) per operation.

## Related patterns

- Memento (state for undo)
- Chain of Responsibility
- Strategy

## In the JDK and libraries

`Runnable`, `Callable`, `javax.swing.Action`, `ExecutorService.submit(...)`.

## The example in this module

_To be written in phase 2._ For now `CommandDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/behavioral/command
```

```bash
./scripts/run.sh oop/behavioral/command
```

or with Maven directly:

```bash
./mvnw -q -pl oop/behavioral/command compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/behavioral/command      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/command
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/behavioral/command           # or .\scripts\k8s-run.ps1
```
