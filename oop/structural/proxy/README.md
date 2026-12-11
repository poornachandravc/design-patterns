# Proxy

**OOP › Structural** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.structural.proxy.ProxyDemo`

## Intent

Provide a surrogate or placeholder for another object to control access to it.

## Problem

Sometimes you must not, or cannot, hand out the real object directly: it is expensive to create, lives in another process, needs access checks, or calls should be cached or logged.

## Solution

The proxy implements the same interface as the real subject and decides when and how to forward calls (virtual/lazy, remote, protection, caching proxies).

## When to use it

- Lazy initialisation of a heavy object.
- Access control, logging, caching or remote access that should be transparent to the caller.

## Trade-offs

- Adds latency and indirection; behaviour hidden behind the proxy can surprise callers.

## Related patterns

- Decorator (same structure, adds behaviour)
- Adapter
- Sidecar / Ambassador (out-of-process proxies)

## In the JDK and libraries

`java.lang.reflect.Proxy`, RMI stubs, Spring AOP proxies, Hibernate lazy-loading proxies.

## The example in this module

_To be written in phase 2._ For now `ProxyDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/structural/proxy
```

```bash
./scripts/run.sh oop/structural/proxy
```

or with Maven directly:

```bash
./mvnw -q -pl oop/structural/proxy compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/structural/proxy      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/proxy
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/structural/proxy           # or .\scripts\k8s-run.ps1
```
