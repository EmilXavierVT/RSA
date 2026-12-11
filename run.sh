#!/usr/bin/env bash
set -euo pipefail

project_dir="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
cd "$project_dir"

mkdir -p target/classes
javac --release 17 -encoding UTF-8 -d target/classes src/main/java/RSA/Main.java
exec java -cp target/classes RSA.Main "$@"
