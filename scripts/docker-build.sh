#!/usr/bin/env bash
# Build the Docker image for one pattern module: design-patterns/<pattern>:latest
# Usage: ./scripts/docker-build.sh microservices/data-management/saga
set -euo pipefail
module="${1:?usage: $0 <module-path>}"
module="${module%/}"
root="$(cd "$(dirname "$0")/.." && pwd)"
[ -f "$root/$module/pom.xml" ] || { echo "No pattern module at '$module'"; exit 1; }
image="design-patterns/$(basename "$module"):latest"
DOCKER_BUILDKIT=1 docker build --build-arg MODULE="$module" -t "$image" "$root"
echo "Built $image   ->   docker run --rm $image"
