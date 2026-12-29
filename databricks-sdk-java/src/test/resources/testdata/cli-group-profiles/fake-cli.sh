#!/bin/sh
set -eu
printf '%s\n' "$*" >> "$CLI_TEST_DIR/args"
if [ "$1" = version ]; then
  cat "$CLI_TEST_DIR/version.json"
  exit 0
fi
if [ -f "$CLI_TEST_DIR/error" ]; then
  cat "$CLI_TEST_DIR/error" >&2
  exit 1
fi
if [ "$1 $2" != 'auth token' ]; then
  exit 2
fi
case "$3" in
  --profile) profile="$4" ;;
  --host) profile=ordinary ;;
  *) exit 3 ;;
esac
group=$(awk -v profile="$profile" '
  /^\[/ { selected = ($0 == "[" profile "]") }
  selected && /^group_id[ ]*=/ { sub(/^[^=]*=[ ]*/, ""); print; exit }
' "$DATABRICKS_CONFIG_FILE")
identity=${group:-ordinary}
phase=initial
if [ -f "$CLI_TEST_DIR/fetched" ]; then
  phase=refreshed
fi
: > "$CLI_TEST_DIR/fetched"
access_token="$identity-$phase"
printf '{"token_type":"Bearer","access_token":"%s","expiry":"2099-01-01T00:00:00Z"}\n' "$access_token"
