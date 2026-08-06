#!/usr/bin/env bash
set -euo pipefail

URL="http://localhost:8080/api/recruiters"

add_recruiter() {
  local name="$1"
  local website="$2"

  curl -s -X POST "$URL" \
    -H "Content-Type: application/json" \
    -d "{\"name\":\"${name}\",\"email\":\"${website}\"}"
  echo "  -> Added: $name"
}

# --- Add your companies below ---
add_recruiter "Amanda" "amanda@email.com"
add_recruiter "Jon" "jon@email.com"
add_recruiter "Tim" "tim@email.com"
add_recruiter "Rose" "rose@email.com"
