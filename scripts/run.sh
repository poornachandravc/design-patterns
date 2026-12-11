#!/usr/bin/env bash
# Build one pattern module and run its main class.
# Usage: ./scripts/run.sh oop/creational/builder
set -euo pipefail
module="${1:?usage: $0 <module-path, e.g. oop/creational/builder>}"
root="$(cd "$(dirname "$0")/.." && pwd)"
cd "$root"
module="${module%/}"
[ -f "$module/pom.xml" ] || { echo "No pattern module at '$module'"; exit 1; }
./mvnw -B -q -pl "$module" -am package -DskipTests
java -jar "$module/target/$(basename "$module").jar" "${@:2}"
