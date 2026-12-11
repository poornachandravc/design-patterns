# Microservices › Cross-cutting concerns

Concerns every service shares: configuration, deployment helpers and security.

| Pattern | Intent | Status |
|---|---|---|
| [Externalized Configuration](externalized-configuration/) | Supply configuration (URLs, credentials, feature flags) to a service from its environment at run time instead of building it in. | Planned (phase 2) |
| [Sidecar](sidecar/) | Deploy a helper component as a separate process or container alongside the service, sharing its lifecycle and network. | Planned (phase 2) |
| [Access Token](access-token/) | Authenticate a request once at the edge and pass a token identifying the caller to the services, which verify it and authorise locally. | Planned (phase 2) |

Every pattern folder is a Maven module with its own README and its own runnable main class.
Back to [Microservices design patterns](../README.md).
