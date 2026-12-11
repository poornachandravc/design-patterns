# Chain of Responsibility

**OOP › Behavioral** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.behavioral.chainofresponsibility.ChainOfResponsibilityDemo`

## Intent

Pass a request along a chain of handlers; each handler either handles it or passes it on.

## Problem

The sender of a request should not have to know which object will handle it, and the set of possible handlers changes over time.

## Solution

Link handlers into a chain. Each one decides whether to process the request, stop it, or forward it to the next handler.

## When to use it

- More than one object may handle a request and the handler is not known up front.
- Processing steps (authentication, validation, logging) should be configurable and reorderable.

## Trade-offs

- A request might fall off the end of the chain unhandled.
- Long chains are hard to debug.

## Related patterns

- Decorator
- Command
- Composite

## In the JDK and libraries

Servlet `Filter` chains, Spring Security filter chain, `java.util.logging.Logger` parent handlers.

## The example in this module

_To be written in phase 2._ For now `ChainOfResponsibilityDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/behavioral/chain-of-responsibility
```

```bash
./scripts/run.sh oop/behavioral/chain-of-responsibility
```

or with Maven directly:

```bash
./mvnw -q -pl oop/behavioral/chain-of-responsibility compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/behavioral/chain-of-responsibility      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/chain-of-responsibility
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/behavioral/chain-of-responsibility           # or .\scripts\k8s-run.ps1
```
