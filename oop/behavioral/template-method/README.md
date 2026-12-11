# Template Method

**OOP › Behavioral** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.behavioral.templatemethod.TemplateMethodDemo`

## Intent

Define the skeleton of an algorithm in a base class and let subclasses redefine some steps without changing its structure.

## Problem

Several classes implement the same algorithm with small variations, and the duplicated control flow drifts apart over time.

## Solution

Put the invariant steps in a final method of an abstract class that calls abstract or hook methods for the parts that vary.

## When to use it

- Several classes share an algorithm outline but differ in specific steps.
- Frameworks that must control the flow and call back into user code.

## Trade-offs

- Inheritance-based: tight coupling to the base class, limited to one variation axis.
- Hard to follow when there are many hooks.

## Related patterns

- Strategy (composition-based alternative)
- Factory Method (often a step of a template method)

## In the JDK and libraries

`java.util.AbstractList`, `InputStream.read(byte[], int, int)`, `HttpServlet.service()` calling `doGet`/`doPost`.

## The example in this module

_To be written in phase 2._ For now `TemplateMethodDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/behavioral/template-method
```

```bash
./scripts/run.sh oop/behavioral/template-method
```

or with Maven directly:

```bash
./mvnw -q -pl oop/behavioral/template-method compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/behavioral/template-method      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/template-method
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/behavioral/template-method           # or .\scripts\k8s-run.ps1
```
