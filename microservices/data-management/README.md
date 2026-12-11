# Microservices › Data management

Keeping data consistent and queryable when every service owns its own database and there are no distributed transactions.

| Pattern | Intent | Status |
|---|---|---|
| [Database per Service](database-per-service/) | Keep each service's persistent data private to that service and accessible only through its API. | Planned (phase 2) |
| [Saga](saga/) | Maintain data consistency across services with a sequence of local transactions, each with a compensating action, instead of one distributed transaction. | Implemented |
| [CQRS](cqrs/) | Separate the model that changes data (commands) from the model that reads it (queries). | Planned (phase 2) |
| [Event Sourcing](event-sourcing/) | Persist an entity as the sequence of events that changed it, and rebuild its current state by replaying them. | Planned (phase 2) |
| [Transactional Outbox](transactional-outbox/) | Update the database and publish a message atomically by writing the message to an outbox table in the same local transaction. | Planned (phase 2) |
| [API Composition](api-composition/) | Implement a query that needs data from several services by calling them and joining the results in memory. | Planned (phase 2) |

Every pattern folder is a Maven module with its own README and its own runnable main class.
Back to [Microservices design patterns](../README.md).
