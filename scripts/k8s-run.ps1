# Run one pattern demo as a Kubernetes Job and print its output.
# Needs the image from scripts\docker-build.ps1, visible to the cluster
# (Docker Desktop and minikube's docker-env share it; for kind run: kind load docker-image <image>).
# Usage: .\scripts\k8s-run.ps1 microservices/data-management/saga
param([Parameter(Mandatory)] [string] $Module)
$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $PSScriptRoot
$Module = $Module.Replace('\', '/').TrimEnd('/')
if (-not (Test-Path (Join-Path $root "$Module/pom.xml"))) { throw "No pattern module at '$Module'" }
$name = Split-Path -Leaf $Module
kubectl apply -f (Join-Path $root 'k8s/namespace.yaml')
kubectl -n design-patterns delete job "$name-demo" --ignore-not-found
$own = Join-Path $root "$Module/k8s/job.yaml"
if (Test-Path $own) {
    kubectl apply -f $own
} else {
    (Get-Content -Raw (Join-Path $root 'k8s/pattern-job.yaml')).Replace('__PATTERN__', $name) | kubectl apply -f -
}
kubectl -n design-patterns wait --for=condition=complete --timeout=120s "job/$name-demo"
kubectl -n design-patterns logs "job/$name-demo"
