# Rate Limiter

**Microservices › Resilience** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.microservices.resilience.ratelimiter.RateLimiterDemo`

## Intent

Limit how many requests a client or service may make in a period of time.

## Problem

Traffic spikes, misbehaving clients or abuse can overload a service and degrade it for everyone.

## Solution

Track requests per key (client, API key, IP) with an algorithm such as token bucket, leaky bucket or sliding window, and reject or delay requests over the limit (HTTP 429).

## When to use it

- Protecting services from overload and enforcing fair usage or quotas.

## Trade-offs

- Distributed limits need shared state (e.g. Redis) and add latency.
- Limits must be tuned and communicated to clients.

## Related patterns

- API Gateway
- Bulkhead
- Circuit Breaker

## In practice

Resilience4j RateLimiter, Bucket4j, Envoy/NGINX rate limiting, API gateway quotas.

## The example in this module

_To be written in phase 2._ For now `RateLimiterDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 microservices/resilience/rate-limiter
```

```bash
./scripts/run.sh microservices/resilience/rate-limiter
```

or with Maven directly:

```bash
./mvnw -q -pl microservices/resilience/rate-limiter compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh microservices/resilience/rate-limiter      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/rate-limiter
```

In Kubernetes (runs the demo as a Job, manifest in [`k8s/job.yaml`](k8s/job.yaml)):

```bash
./scripts/k8s-run.sh microservices/resilience/rate-limiter           # or .\scripts\k8s-run.ps1
```
