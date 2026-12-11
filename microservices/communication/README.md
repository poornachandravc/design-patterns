# Microservices › Communication

How clients reach services, how services find and call each other, and how to make messaging safe.

| Pattern | Intent | Status |
|---|---|---|
| [API Gateway](api-gateway/) | Provide a single entry point for clients that routes, composes and secures requests to the services behind it. | Planned (phase 2) |
| [Backends for Frontends](backends-for-frontends/) | Give each kind of client (web, mobile, partner API) its own gateway tailored to its needs. | Planned (phase 2) |
| [Idempotent Consumer](idempotent-consumer/) | Make message handlers safe to run more than once for the same message. | Planned (phase 2) |
| [Service Discovery](service-discovery/) | Let clients find the current network locations of service instances that start, stop and move dynamically. | Planned (phase 2) |

Every pattern folder is a Maven module with its own README and its own runnable main class.
Back to [Microservices design patterns](../README.md).
