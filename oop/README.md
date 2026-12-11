# Object-oriented design patterns

This folder is about **design inside one program**: how classes and objects are created, put together and
made to collaborate. The patterns are the 23 classic *Gang of Four* patterns (Gamma, Helm, Johnson,
Vlissides — *Design Patterns: Elements of Reusable Object-Oriented Software*, 1994), shown in modern Java 21.

Each pattern is a named, reusable answer to a design problem that keeps coming back. Learning them gives you:

- **A vocabulary.** "Wrap it in a decorator" says in four words what would otherwise take a paragraph.
- **Proven trade-offs.** Each pattern has known costs; knowing them stops you using a pattern where it does not fit.
- **The foundations of frameworks.** Spring, the JDK and most libraries are built from these patterns
  (proxies, factories, template methods, observers), so recognising them makes those libraries easier to read.

The patterns are grouped the way the GoF book groups them:

| Category | Question it answers | Patterns |
|---|---|---|
| [Creational](creational/) | How do objects get created? | 5 |
| [Structural](structural/) | How are classes and objects composed into bigger structures? | 7 |
| [Behavioral](behavioral/) | How do objects communicate and share responsibilities? | 11 |

Many of these ideas reappear at a larger scale in [microservices](../microservices/README.md): Facade becomes the
API Gateway, Proxy becomes the Sidecar, Adapter becomes the Anti-Corruption Layer, Observer becomes publish/subscribe.

## How a pattern module looks

```
oop/<category>/<pattern>/
├── README.md        intent, problem, solution, trade-offs, how to run
├── pom.xml          sets main.class, inherits everything else
└── src/main/java/com/designpatterns/oop/<category>/<pattern>/<Pattern>Demo.java
```

Run any of them from the repository root, for example:

```powershell
.\scripts\run.ps1 oop/creational/builder
```

## Catalog

### [Creational](creational/)

How objects get created. These patterns hide *which* concrete class is instantiated and *how*, so callers depend on abstractions instead of `new ConcreteThing()`.

| Pattern | Intent | Status |
|---|---|---|
| [Singleton](creational/singleton/) | Ensure a class has exactly one instance and provide a single, global point of access to it. | Planned (phase 2) |
| [Factory Method](creational/factory-method/) | Define an interface for creating an object, but let a subclass or a dedicated method decide which concrete class to instantiate. | Planned (phase 2) |
| [Abstract Factory](creational/abstract-factory/) | Provide an interface for creating families of related objects without specifying their concrete classes. | Planned (phase 2) |
| [Builder](creational/builder/) | Separate the step-by-step construction of a complex object from its final representation. | Planned (phase 2) |
| [Prototype](creational/prototype/) | Create new objects by copying an existing, pre-configured instance. | Planned (phase 2) |

### [Structural](structural/)

How classes and objects are composed into larger structures while keeping those structures flexible and efficient.

| Pattern | Intent | Status |
|---|---|---|
| [Adapter](structural/adapter/) | Convert the interface of a class into another interface that clients expect. | Planned (phase 2) |
| [Bridge](structural/bridge/) | Decouple an abstraction from its implementation so that the two can vary independently. | Planned (phase 2) |
| [Composite](structural/composite/) | Compose objects into tree structures and let clients treat individual objects and compositions uniformly. | Planned (phase 2) |
| [Decorator](structural/decorator/) | Attach additional responsibilities to an object dynamically by wrapping it in objects with the same interface. | Planned (phase 2) |
| [Facade](structural/facade/) | Provide a unified, simpler interface to a set of interfaces in a subsystem. | Planned (phase 2) |
| [Flyweight](structural/flyweight/) | Use sharing to support large numbers of fine-grained objects efficiently. | Planned (phase 2) |
| [Proxy](structural/proxy/) | Provide a surrogate or placeholder for another object to control access to it. | Planned (phase 2) |

### [Behavioral](behavioral/)

How objects communicate and how responsibilities and algorithms are assigned between them.

| Pattern | Intent | Status |
|---|---|---|
| [Chain of Responsibility](behavioral/chain-of-responsibility/) | Pass a request along a chain of handlers; each handler either handles it or passes it on. | Planned (phase 2) |
| [Command](behavioral/command/) | Encapsulate a request as an object, so you can parameterise, queue, log and undo operations. | Planned (phase 2) |
| [Interpreter](behavioral/interpreter/) | Represent a simple grammar as classes and interpret sentences in that language by evaluating the resulting tree. | Planned (phase 2) |
| [Iterator](behavioral/iterator/) | Access the elements of a collection sequentially without exposing its underlying representation. | Planned (phase 2) |
| [Mediator](behavioral/mediator/) | Define an object that encapsulates how a set of objects interact, so they do not refer to each other directly. | Planned (phase 2) |
| [Memento](behavioral/memento/) | Capture and externalise an object's internal state so it can be restored later, without breaking encapsulation. | Planned (phase 2) |
| [Observer](behavioral/observer/) | Define a one-to-many dependency so that when one object changes state, all its dependents are notified automatically. | Planned (phase 2) |
| [State](behavioral/state/) | Let an object change its behaviour when its internal state changes; it appears to change its class. | Planned (phase 2) |
| [Strategy](behavioral/strategy/) | Define a family of algorithms, encapsulate each one and make them interchangeable. | Planned (phase 2) |
| [Template Method](behavioral/template-method/) | Define the skeleton of an algorithm in a base class and let subclasses redefine some steps without changing its structure. | Planned (phase 2) |
| [Visitor](behavioral/visitor/) | Represent an operation to be performed on the elements of an object structure without changing their classes. | Planned (phase 2) |
