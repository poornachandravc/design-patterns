# Interpreter

**OOP › Behavioral** · Status: **Planned (phase 2)** · Main class: `com.designpatterns.oop.behavioral.interpreter.InterpreterDemo`

## Intent

Represent a simple grammar as classes and interpret sentences in that language by evaluating the resulting tree.

## Problem

A recurring kind of problem is easiest to express in a small language (rules, filters, expressions) and you need to evaluate sentences of it.

## Solution

Model each grammar rule as a class (terminal and non-terminal expressions). Parse input into an abstract syntax tree and call `interpret(context)` on its root.

## When to use it

- The grammar is small and stable.
- Efficiency is not the main concern.

## Trade-offs

- Complex grammars produce an unmanageable number of classes; use a parser generator instead.

## Related patterns

- Composite (the syntax tree)
- Visitor (operations on the tree)
- Flyweight (shared terminals)

## In the JDK and libraries

`java.util.regex.Pattern`, `java.text.Format` subclasses, Spring Expression Language (SpEL).

## The example in this module

_To be written in phase 2._ For now `InterpreterDemo` prints the intent of the pattern.

## Run it

From the repository root:

```powershell
.\scripts\run.ps1 oop/behavioral/interpreter
```

```bash
./scripts/run.sh oop/behavioral/interpreter
```

or with Maven directly:

```bash
./mvnw -q -pl oop/behavioral/interpreter compile exec:java
```

In Docker:

```bash
./scripts/docker-build.sh oop/behavioral/interpreter      # or .\scripts\docker-build.ps1
docker run --rm design-patterns/interpreter
```

In Kubernetes (runs the demo as a Job from the shared template [`k8s/pattern-job.yaml`](../../../k8s/pattern-job.yaml)):

```bash
./scripts/k8s-run.sh oop/behavioral/interpreter           # or .\scripts\k8s-run.ps1
```
