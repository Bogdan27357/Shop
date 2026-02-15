#!/bin/sh
MAVEN_HOME="$(cd "$(dirname "$0")" && pwd)/tools/apache-maven-3.9.11"
MVN_CMD="$MAVEN_HOME/bin/mvn"

if [ ! -f "$MVN_CMD" ]; then
  echo "Local Maven not found at $MVN_CMD"
  exit 1
fi

exec "$MVN_CMD" "$@"
