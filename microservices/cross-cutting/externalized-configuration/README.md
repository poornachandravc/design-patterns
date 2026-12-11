# Externalized Configuration

**Microservices › Cross-cutting concerns** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.crosscutting.externalizedconfiguration.ExternalizedConfigurationDemo`

## Intent

Supply configuration (URLs, credentials, feature flags) to a service from its environment at run time instead of building it in.

## Problem

Baking environment-specific settings into the artifact means rebuilding for every environment, and leaks secrets into images and repositories.

## Solution

Build one artifact and read configuration from environment variables, mounted files or a configuration server when the service starts (or continuously).

## When to use it

- The same artifact runs in several environments.
- Secrets must stay out of source control and images.

## Trade-offs

- Configuration becomes a deployable of its own that needs versioning and validation.

## Related patterns

- Sidecar
- Service Discovery
- Twelve-Factor App

## In practice

Kubernetes ConfigMaps and Secrets, Spring Cloud Config, HashiCorp Vault.

## The example in this module

_To be written in phase 2._ For now `ExternalizedConfigurationDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/cross-cutting/externalized-configuration
```

```bash
./scripts/run.sh microservices/cross-cutting/externalized-configuration
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/cross-cutting/externalized-configuration compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/cross-cutting/externalized-configuration      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/externalized-configuration
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/cross-cutting/externalized-configuration           # or .\scripts\k8s-run.ps1
```
