# Build the Docker image for one pattern module: design-patterns/<pattern>:latest
# Usage: .\scripts\docker-build.ps1 microservices/data-management/saga
param([Parameter(Mandatory)] [string] $Module)
$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $PSScriptRoot
$Module = $Module.Replace('\', '/').TrimEnd('/')
if (-not (Test-Path (Join-Path $root "$Module/pom.xml"))) { throw "No pattern module at '$Module'" }
$image = "design-patterns/$(Split-Path -Leaf $Module):latest"
$env:DOCKER_BUILDKIT = '1'
docker build --build-arg "MODULE=$Module" -t $image $root
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
Write-Host "Built $image   ->   docker run --rm $image"
