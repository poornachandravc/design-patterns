# Microservices design patterns

This folder is about **design across many programs**: a system built as a set of small, independently
deployable services, each owning its data and talking to the others over the network.

Splitting a system this way buys independent deployment, scaling and team ownership, but it replaces
in-process calls and database transactions with networks that fail, data that is spread out, and
many moving parts to observe. The patterns here are the established answers to those new problems.
The catalogue follows the structure popularised by Chris Richardson's [microservices.io](https://microservices.io/patterns/).

| Category | Question it answers | Patterns |
|---|---|---|
| [Decomposition](decomposition/) | Where do the service boundaries go, and how do we get there from a monolith? | 4 |
| [Data management](data-management/) | How do we keep data consistent and queryable when each service owns its database? | 6 |
| [Communication](communication/) | How do clients reach services and services reach each other, safely? | 4 |
| [Resilience](resilience/) | How do we survive slow or failing dependencies? | 4 |
| [Observability](observability/) | How do we see what the system is doing? | 3 |
| [Cross-cutting concerns](cross-cutting/) | Configuration, deployment helpers and security that every service needs. | 3 |

## How a pattern module looks

The examples are plain Java with in-memory stand-ins for databases, brokers and remote services, so each
one runs with `java -jar` and no infrastructure. They are also packaged as container images and can run on Kubernetes.

```
microservices/<category>/<pattern>/
├── README.md        intent, problem, solution, trade-offs, how to run
├── pom.xml          sets main.class, inherits everything else
├── k8s/job.yaml     runs the demo in Kubernetes (phase 2 may add Deployments/Services)
└── src/main/java/com/designpatterns/microservices/<category>/<pattern>/...
```

Run one from the repository root, for example:

```powershell
.\scripts\run.ps1 microservices/data-management/saga
```

## Catalog

### [Decomposition](decomposition/)

How to split a system into services with clear ownership, and how to get from a monolith to that split.

| Pattern | Intent | Status |
|---|---|---|
| [Decompose by Business Capability](decomposition/decompose-by-business-capability/) | Define services around what the business does (ordering, billing, shipping) rather than around technical layers. | Planned (phase 2) |
| [Decompose by Subdomain](decomposition/decompose-by-subdomain/) | Define services that correspond to Domain-Driven Design subdomains and bounded contexts. | Planned (phase 2) |
| [Strangler Fig](decomposition/strangler-fig/) | Incrementally replace a legacy system by routing features one at a time to new services until the old system can be retired. | Planned (phase 2) |
| [Anti-Corruption Layer](decomposition/anti-corruption-layer/) | Put a translation layer between a service and a legacy or external system so the foreign model does not leak into yours. | Planned (phase 2) |

### [Data management](data-management/)

Keeping data consistent and queryable when every service owns its own database and there are no distributed transactions.

| Pattern | Intent | Status |
|---|---|---|
| [Database per Service](data-management/database-per-service/) | Keep each service's persistent data private to that service and accessible only through its API. | Planned (phase 2) |
| [Saga](data-management/saga/) | Maintain data consistency across services with a sequence of local transactions, each with a compensating action, instead of one distributed transaction. | Implemented |
| [CQRS](data-management/cqrs/) | Separate the model that changes data (commands) from the model that reads it (queries). | Planned (phase 2) |
| [Event Sourcing](data-management/event-sourcing/) | Persist an entity as the sequence of events that changed it, and rebuild its current state by replaying them. | Planned (phase 2) |
| [Transactional Outbox](data-management/transactional-outbox/) | Update the database and publish a message atomically by writing the message to an outbox table in the same local transaction. | Planned (phase 2) |
| [API Composition](data-management/api-composition/) | Implement a query that needs data from several services by calling them and joining the results in memory. | Planned (phase 2) |

### [Communication](communication/)

How clients reach services, how services find and call each other, and how to make messaging safe.

| Pattern | Intent | Status |
|---|---|---|
| [API Gateway](communication/api-gateway/) | Provide a single entry point for clients that routes, composes and secures requests to the services behind it. | Planned (phase 2) |
| [Backends for Frontends](communication/backends-for-frontends/) | Give each kind of client (web, mobile, partner API) its own gateway tailored to its needs. | Planned (phase 2) |
| [Idempotent Consumer](communication/idempotent-consumer/) | Make message handlers safe to run more than once for the same message. | Planned (phase 2) |
| [Service Discovery](communication/service-discovery/) | Let clients find the current network locations of service instances that start, stop and move dynamically. | Planned (phase 2) |

### [Resilience](resilience/)

Surviving partial failure: slow or broken dependencies must not take the whole system down.

| Pattern | Intent | Status |
|---|---|---|
| [Circuit Breaker](resilience/circuit-breaker/) | Stop calling a dependency that keeps failing, fail fast for a while, then probe it carefully before resuming. | Planned (phase 2) |
| [Retry](resilience/retry/) | Automatically retry operations that fail for transient reasons, with backoff and a limit. | Planned (phase 2) |
| [Bulkhead](resilience/bulkhead/) | Isolate resources per dependency or workload so that one failing part cannot exhaust everything. | Planned (phase 2) |
| [Rate Limiter](resilience/rate-limiter/) | Limit how many requests a client or service may make in a period of time. | Planned (phase 2) |

### [Observability](observability/)

Understanding what a distributed system is doing and why, from the outside.

| Pattern | Intent | Status |
|---|---|---|
| [Health Check API](observability/health-check/) | Expose an endpoint that reports whether a service instance is alive and ready to handle requests. | Planned (phase 2) |
| [Distributed Tracing](observability/distributed-tracing/) | Follow a single request as it flows through many services by propagating a trace id and recording timed spans. | Planned (phase 2) |
| [Log Aggregation](observability/log-aggregation/) | Collect the logs of all service instances into one central, searchable store. | Planned (phase 2) |

### [Cross-cutting concerns](cross-cutting/)

Concerns every service shares: configuration, deployment helpers and security.

| Pattern | Intent | Status |
|---|---|---|
| [Externalized Configuration](cross-cutting/externalized-configuration/) | Supply configuration (URLs, credentials, feature flags) to a service from its environment at run time instead of building it in. | Planned (phase 2) |
| [Sidecar](cross-cutting/sidecar/) | Deploy a helper component as a separate process or container alongside the service, sharing its lifecycle and network. | Planned (phase 2) |
| [Access Token](cross-cutting/access-token/) | Authenticate a request once at the edge and pass a token identifying the caller to the services, which verify it and authorise locally. | Planned (phase 2) |
