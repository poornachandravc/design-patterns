# Build one pattern module and run its main class.
# Usage: .\scripts\run.ps1 oop/creational/builder
param([Parameter(Mandatory)] [string] $Module)
$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $PSScriptRoot
$Module = $Module.Replace('\', '/').TrimEnd('/')
if (-not (Test-Path (Join-Path $root "$Module/pom.xml"))) { throw "No pattern module at '$Module'" }
Push-Location $root
try {
    & .\mvnw.cmd -B -q -pl $Module -am package -DskipTests
    if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
    $name = Split-Path -Leaf $Module
    & java -jar "$Module/target/$name.jar" @args
    exit $LASTEXITCODE
} finally { Pop-Location }
