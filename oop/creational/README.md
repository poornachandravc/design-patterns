# OOP › Creational

How objects get created. These patterns hide *which* concrete class is instantiated and *how*, so callers depend on abstractions instead of `new ConcreteThing()`.

| Pattern | Intent | Status |
|---|---|---|
| [Singleton](singleton/) | Ensure a class has exactly one instance and provide a single, global point of access to it. | Planned (phase 2) |
| [Factory Method](factory-method/) | Define an interface for creating an object, but let a subclass or a dedicated method decide which concrete class to instantiate. | Planned (phase 2) |
| [Abstract Factory](abstract-factory/) | Provide an interface for creating families of related objects without specifying their concrete classes. | Planned (phase 2) |
| [Builder](builder/) | Separate the step-by-step construction of a complex object from its final representation. | Planned (phase 2) |
| [Prototype](prototype/) | Create new objects by copying an existing, pre-configured instance. | Planned (phase 2) |

Every pattern folder is a Maven module with its own README and its own runnable main class.
Back to [Object-oriented design patterns](../README.md).
