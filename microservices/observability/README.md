# Microservices › Observability

Understanding what a distributed system is doing and why, from the outside.

| Pattern | Intent | Status |
|---|---|---|
| [Health Check API](health-check/) | Expose an endpoint that reports whether a service instance is alive and ready to handle requests. | Planned (phase 2) |
| [Distributed Tracing](distributed-tracing/) | Follow a single request as it flows through many services by propagating a trace id and recording timed spans. | Planned (phase 2) |
| [Log Aggregation](log-aggregation/) | Collect the logs of all service instances into one central, searchable store. | Planned (phase 2) |

Every pattern folder is a Maven module with its own README and its own runnable main class.
Back to [Microservices design patterns](../README.md).
