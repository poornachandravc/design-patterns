# Microservices › Decomposition

How to split a system into services with clear ownership, and how to get from a monolith to that split.

| Pattern | Intent | Status |
|---|---|---|
| [Decompose by Business Capability](decompose-by-business-capability/) | Define services around what the business does (ordering, billing, shipping) rather than around technical layers. | Planned (phase 2) |
| [Decompose by Subdomain](decompose-by-subdomain/) | Define services that correspond to Domain-Driven Design subdomains and bounded contexts. | Planned (phase 2) |
| [Strangler Fig](strangler-fig/) | Incrementally replace a legacy system by routing features one at a time to new services until the old system can be retired. | Planned (phase 2) |
| [Anti-Corruption Layer](anti-corruption-layer/) | Put a translation layer between a service and a legacy or external system so the foreign model does not leak into yours. | Planned (phase 2) |

Every pattern folder is a Maven module with its own README and its own runnable main class.
Back to [Microservices design patterns](../README.md).
