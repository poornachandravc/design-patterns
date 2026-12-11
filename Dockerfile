# syntax=docker/dockerfile:1
#
# One Dockerfile for every pattern. Pick the module with the MODULE build argument:
#
#   docker build --build-arg MODULE=microservices/data-management/saga -t design-patterns/saga .
#   docker run --rm design-patterns/saga
#
# scripts/docker-build.(sh|ps1) <module-path> does exactly this and names the image for you.

# ---- build stage: compile and package only the requested module (plus its parent poms) ----
FROM maven:3.9-eclipse-temurin-21 AS build
ARG MODULE
WORKDIR /workspace
COPY . .
RUN --mount=type=cache,target=/root/.m2 \
    test -n "$MODULE" || { echo "Set --build-arg MODULE=<path to a pattern module>"; exit 1; }; \
    mvn -B -q -pl "$MODULE" -am package -DskipTests \
 && cp "$MODULE"/target/*.jar /app.jar

# ---- runtime stage: just a JRE and the runnable jar ----
FROM eclipse-temurin:21-jre
ARG MODULE
LABEL org.opencontainers.image.title="design-patterns" \
      org.opencontainers.image.description="Runnable design pattern demo: ${MODULE}"
WORKDIR /app
COPY --from=build /app.jar /app/app.jar
# Non-root, numeric so Kubernetes can verify runAsNonRoot.
USER 10001:10001
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75"
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
