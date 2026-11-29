#!/usr/bin/env bash
# Adds the one edge the profile feature wants (profile -> orders) to
# the broken graph and shows Gradle refusing to build it.
set -u
cd "$(dirname "$0")/.."
./gradlew :app:assembleBrokenDebug -PcloseCycle --console=plain 2>&1 \
    | sed -n '/What went wrong/,/^$/p' \
    | head -n 14
