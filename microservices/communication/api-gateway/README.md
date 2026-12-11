# API Gateway

**Microservices › Communication** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.communication.apigateway.ApiGatewayDemo`

## Intent

Provide a single entry point for clients that routes, composes and secures requests to the services behind it.

## Problem

Letting clients call dozens of services directly couples them to the internal topology, multiplies round trips and duplicates authentication, TLS and rate limiting everywhere.

## Solution

Put a gateway in front of the services. It routes requests, can aggregate responses, translates protocols and handles cross-cutting concerns like authentication and throttling.

## When to use it

- External clients consume functionality from many services.

## Trade-offs

- Another component to develop, deploy and scale; can become a bottleneck or a single point of failure.
- Risk of business logic creeping into the gateway.

## Related patterns

- Backends for Frontends
- API Composition
- Facade
- Access Token
- Rate Limiter

## In practice

Spring Cloud Gateway, Kong, Envoy, NGINX, AWS API Gateway, Kubernetes Gateway API.

## The example in this module

_To be written in phase 2._ For now `ApiGatewayDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/communication/api-gateway
```

```bash
./scripts/run.sh microservices/communication/api-gateway
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/communication/api-gateway compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/communication/api-gateway      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/api-gateway
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/communication/api-gateway           # or .\scripts\k8s-run.ps1
```
