# design-patterns

A learning repository of **object-oriented** and **microservices** design patterns. Every pattern lives in its own
folder with a README explaining it and a runnable `main` that demonstrates it. The whole repository is one Maven
build, and any pattern can be run locally, in Docker or in Kubernetes.

| Folder | What it covers |
|---|---|
| [`oop/`](oop/README.md) | The 23 Gang of Four patterns — design *inside* one program. Creational, structural, behavioral. |
| [`microservices/`](microservices/README.md) | Patterns for systems made of many services — decomposition, data management, communication, resilience, observability, cross-cutting concerns. |

## Roadmap

- **Phase 1 (done)** — folder structure, a README per area, category and pattern, Maven multi-module build,
  Docker and Kubernetes support. Every pattern has a placeholder `main`; [Saga](microservices/data-management/saga/) is fully implemented.
- **Phase 2** — implement the remaining patterns, each with a focused example and tests.

## Layout

```
design-patterns/
├── pom.xml                      root build: Java 21, plugin versions, JUnit 5, runnable jars
├── mvnw, mvnw.cmd, .mvn/        Maven wrapper (no local Maven install needed)
├── Dockerfile                   one image definition for any pattern (MODULE build argument)
├── k8s/                         namespace + Job template shared by patterns without their own k8s/
├── scripts/                     run / docker-build / k8s-run helpers (.sh and .ps1)
├── oop/
│   ├── creational/<pattern>/
│   ├── structural/<pattern>/
│   └── behavioral/<pattern>/
└── microservices/
    ├── decomposition/<pattern>/
    ├── data-management/<pattern>/      e.g. saga/
    ├── communication/<pattern>/
    ├── resilience/<pattern>/
    ├── observability/<pattern>/
    └── cross-cutting/<pattern>/
```

Each `<pattern>/` folder is a Maven module:

```
<pattern>/
├── README.md                    intent, problem, solution, trade-offs, related patterns, how to run
├── pom.xml                      only sets main.class; everything else is inherited
├── k8s/job.yaml                 (microservices only) Kubernetes manifest for the demo
└── src/main/java/com/designpatterns/<area>/<category>/<pattern>/<Pattern>Demo.java
```

Packages drop hyphens: `microservices/data-management/saga` → `com.designpatterns.microservices.datamanagement.saga`.
Maven `artifactId` = folder name, which is also the jar name (`target/<pattern>.jar`) and the image name
(`design-patterns/<pattern>`).

## Prerequisites

- JDK 21+
- Maven 3.8.5+ **or** just the included wrapper (`mvnw` / `mvnw.cmd`, downloads Maven 3.9.9 on first use)
- Docker (optional) and `kubectl` with a local cluster such as Docker Desktop, minikube or kind (optional)

## Build everything

```powershell
.\mvnw.cmd clean verify
```

```bash
./mvnw clean verify
```

## Run one pattern

Pass the pattern's folder path. On Windows:

```powershell
.\scripts\run.ps1 microservices/data-management/saga
```

On Linux/macOS/Git Bash:

```bash
./scripts/run.sh oop/creational/builder
```

Or with Maven directly, or with the jar:

```bash
./mvnw -q -pl oop/creational/builder compile exec:java
java -jar oop/creational/builder/target/builder.jar      # after a package/verify
```

## Docker

One multi-stage [`Dockerfile`](Dockerfile) builds any pattern; the `MODULE` build argument chooses which.

```powershell
.\scripts\docker-build.ps1 microservices/data-management/saga
```

```bash
docker run --rm design-patterns/saga
```

## Kubernetes

The demos run to completion, so they run as Kubernetes **Jobs** in the `design-patterns` namespace.
Microservices patterns carry their own manifest in `k8s/job.yaml`; OOP patterns use the shared
[`k8s/pattern-job.yaml`](k8s/pattern-job.yaml) template.

```powershell
.\scripts\docker-build.ps1 microservices/data-management/saga
.\scripts\k8s-run.ps1 microservices/data-management/saga
```

The image is used with `imagePullPolicy: IfNotPresent`, so it must be visible to the cluster: Docker Desktop's
Kubernetes shares the local images; with kind run `kind load docker-image design-patterns/<pattern>:latest`;
with minikube build after `minikube docker-env`.

## Adding a new pattern

1. Create `<area>/<category>/<pattern>/` with a `pom.xml` copied from a sibling; change `artifactId`, `name`,
   `description` and `main.class`.
2. Add `<module><pattern></module>` to the category's `pom.xml`.
3. Add the code under `src/main/java/com/designpatterns/<area>/<category>/<pattern>/` and tests under `src/test/java/`.
4. Write the `README.md` (same sections as the others) and add a row to the category README and the area README.
5. For microservices patterns, copy `k8s/job.yaml` from a sibling and rename it.
6. `./mvnw verify` and `./scripts/run.sh <path>`.
