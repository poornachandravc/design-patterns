# Abstract Factory

**OOP › Creational** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.creational.abstractfactory.AbstractFactoryDemo`

## Intent

Provide an interface for creating families of related objects without specifying their concrete classes.

## Problem

Some objects only work together: widgets of one look-and-feel, the connection/statement/result-set objects of one database driver. Mixing products from different families breaks things in subtle ways.

## Solution

Declare a factory interface with one creation method per product. Each family gets its own concrete factory. The client is handed one factory and can only ever build a consistent family.

## When to use it

- A system must be independent of how its products are created and must use one family at a time.
- You want to swap a whole family (theme, vendor, environment) in one place.

## Trade-offs

- Adding a new *kind* of product means changing the interface and every factory.
- More types than a simple factory method.

## Related patterns

- Factory Method (each create method)
- Singleton (one factory per family)
- Bridge

## In the JDK and libraries

`javax.xml.parsers.DocumentBuilderFactory`, `java.sql.Connection` (creates statements for its own driver).

## The example in this module

_To be written in phase 2._ For now `AbstractFactoryDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/creational/abstract-factory
```

```bash
./scripts/run.sh oop/creational/abstract-factory
```

or with Maven directly:

```bash
./mvnw -q -pl oop/creational/abstract-factory compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/creational/abstract-factory      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/abstract-factory
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/creational/abstract-factory           # or .\scripts\k8s-run.ps1
```
