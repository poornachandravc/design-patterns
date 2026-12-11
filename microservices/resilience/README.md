# Microservices › Resilience

Surviving partial failure: slow or broken dependencies must not take the whole system down.

| Pattern | Intent | Status |
|---|---|---|
| [Circuit Breaker](circuit-breaker/) | Stop calling a dependency that keeps failing, fail fast for a while, then probe it carefully before resuming. | Planned (phase 2) |
| [Retry](retry/) | Automatically retry operations that fail for transient reasons, with backoff and a limit. | Planned (phase 2) |
| [Bulkhead](bulkhead/) | Isolate resources per dependency or workload so that one failing part cannot exhaust everything. | Planned (phase 2) |
| [Rate Limiter](rate-limiter/) | Limit how many requests a client or service may make in a period of time. | Planned (phase 2) |

Every pattern folder is a Maven module with its own README and its own runnable main class.
Back to [Microservices design patterns](../README.md).
