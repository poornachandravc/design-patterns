# Anti-Corruption Layer

**Microservices › Decomposition** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.decomposition.anticorruptionlayer.AntiCorruptionLayerDemo`

## Intent

Put a translation layer between a service and a legacy or external system so the foreign model does not leak into yours.

## Problem

Integrating with a legacy system or third-party API tempts you to adopt its data model and quirks, which then spread through your clean domain model.

## Solution

Introduce a layer (facades, adapters, translators) that converts between your model and the external one at the boundary. Only this layer knows the foreign model.

## When to use it

- Integrating with legacy systems during a migration.
- Consuming third-party APIs whose model does not match your domain.

## Trade-offs

- An extra component to build, run and keep in sync with both sides.
- Can add latency.

## Related patterns

- Adapter and Facade (the in-process building blocks)
- Strangler Fig
- Decompose by Subdomain

## In practice

Translators at bounded-context boundaries; legacy integration services.

## The example in this module

_To be written in phase 2._ For now `AntiCorruptionLayerDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/decomposition/anti-corruption-layer
```

```bash
./scripts/run.sh microservices/decomposition/anti-corruption-layer
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/decomposition/anti-corruption-layer compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/decomposition/anti-corruption-layer      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/anti-corruption-layer
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/decomposition/anti-corruption-layer           # or .\scripts\k8s-run.ps1
```
