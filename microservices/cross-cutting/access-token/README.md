# Access Token

**Microservices › Cross-cutting concerns** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.crosscutting.accesstoken.AccessTokenDemo`

## Intent

Authenticate a request once at the edge and pass a token identifying the caller to the services, which verify it and authorise locally.

## Problem

Services need to know who is calling and what they may do, but having every service talk to the identity provider (or share sessions) couples them and adds latency.

## Solution

The gateway authenticates the user and forwards a signed token (typically a JWT) with each request. Services validate the signature and claims and make their own authorisation decisions.

## When to use it

- Any system where identity must flow across service calls.

## Trade-offs

- Revocation is hard with long-lived self-contained tokens.
- Key rotation and token propagation through async messaging must be handled.

## Related patterns

- API Gateway
- Backends for Frontends

## In practice

OAuth 2.0 / OpenID Connect, JWT, Spring Security resource servers, Keycloak.

## The example in this module

_To be written in phase 2._ For now `AccessTokenDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/cross-cutting/access-token
```

```bash
./scripts/run.sh microservices/cross-cutting/access-token
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/cross-cutting/access-token compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/cross-cutting/access-token      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/access-token
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/cross-cutting/access-token           # or .\scripts\k8s-run.ps1
```
