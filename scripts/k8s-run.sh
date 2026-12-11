#!/usr/bin/env bash
# Run one pattern demo as a Kubernetes Job and print its output.
# Needs the image from scripts/docker-build.sh, visible to the cluster
# (Docker Desktop and minikube's docker-env share it; for kind run: kind load docker-image <image>).
# Usage: ./scripts/k8s-run.sh microservices/data-management/saga
set -euo pipefail
module="${1:?usage: $0 <module-path>}"
module="${module%/}"
root="$(cd "$(dirname "$0")/.." && pwd)"
[ -f "$root/$module/pom.xml" ] || { echo "No pattern module at '$module'"; exit 1; }
name="$(basename "$module")"
kubectl apply -f "$root/k8s/namespace.yaml"
kubectl -n design-patterns delete job "$name-demo" --ignore-not-found
if [ -f "$root/$module/k8s/job.yaml" ]; then
  kubectl apply -f "$root/$module/k8s/job.yaml"
else
  sed "s/__PATTERN__/$name/g" "$root/k8s/pattern-job.yaml" | kubectl apply -f -
fi
kubectl -n design-patterns wait --for=condition=complete --timeout=120s "job/$name-demo" || true
kubectl -n design-patterns logs "job/$name-demo"
