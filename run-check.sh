#!/usr/bin/env bash
set -euo pipefail

require() {
  command -v "$1" >/dev/null 2>&1 || { echo "NO: $1"; exit 1; }
  echo "OK: $1"
}

require java
require mvn
require adb
require appium
require curl

echo "== ADB devices =="
adb devices

if ! adb devices | awk 'NR>1 {print $2}' | grep -q '^device$'; then
  echo "NO: no connected device/emulator in 'device' state"
  echo "Hint: start Android Emulator, then re-run"
  exit 1
fi

APPIUM_URL="${APPIUM_URL:-http://127.0.0.1:4723}"
APPIUM_LOG="${APPIUM_LOG:-appium.log}"

if ! curl -sf "${APPIUM_URL}/status" >/dev/null; then
  echo "== Starting Appium server =="
  nohup appium --address 127.0.0.1 --port 4723 > "${APPIUM_LOG}" 2>&1 &
  APPIUM_PID=$!
  echo "Appium PID=${APPIUM_PID}"
  for i in $(seq 1 20); do
    if curl -sf "${APPIUM_URL}/status" >/dev/null; then
      break
    fi
    sleep 1
  done
  curl -sf "${APPIUM_URL}/status" >/dev/null || { echo "NO: Appium didn't start"; exit 1; }
fi

echo "== Run all tests =="
mvn -q -Dgroups=web test
mvn -q -Dgroups=mobile test

echo "OK: all done"
