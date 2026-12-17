#!/bin/sh
# Read the DB password from a Docker secret
if [ -n "${DB_PASSWORD_FILE:-}" ]; then
  if [ -r "$DB_PASSWORD_FILE" ]; then
    DB_PASSWORD="$(cat "$DB_PASSWORD_FILE")"
    export DB_PASSWORD
  else
    echo "setenv.sh: cannot read DB_PASSWORD_FILE ($DB_PASSWORD_FILE)" >&2
  fi
fi

# Resolve ${...} in context.xml from environment variables
CATALINA_OPTS="$CATALINA_OPTS -Dorg.apache.tomcat.util.digester.PROPERTY_SOURCE=org.apache.tomcat.util.digester.EnvironmentPropertySource"
export CATALINA_OPTS
