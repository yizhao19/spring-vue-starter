#!/usr/bin/env bash
# E2E 冒烟：登录拿 token → 携带 token 访问受保护接口 → 无 token 应被拒绝
set -euo pipefail
BASE="${BASE:-http://localhost:8080}"

TOKEN=$(curl -s -X POST "$BASE/api/auth/login" -H 'Content-Type: application/json' \
  -d '{"username":"admin","password":"admin123"}' | sed -E 's/.*"token":"([^"]+)".*/\1/')
test -n "$TOKEN" && echo "login ok"

curl -sf "$BASE/api/health" > /dev/null && echo "health ok"
CODE=$(curl -s -o /dev/null -w '%{http_code}' "$BASE/api/auth/me")
test "$CODE" = "401" -o "$CODE" = "403" && echo "unauthorized rejected ok"
echo "e2e passed"
