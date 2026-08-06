#!/usr/bin/env bash
set -euo pipefail

URL="http://localhost:8080/api/companies"

add_company() {
  local name="$1"
  local website="$2"

  curl -s -X POST "$URL" \
    -H "Content-Type: application/json" \
    -d "{\"name\":\"${name}\",\"website\":\"${website}\"}"
  echo "  -> Added: $name"
}

# --- Add your companies below ---
add_company "Google" "https://www.google.com"
add_company "Microsoft" "https://www.microsoft.com"
add_company "LendingTree" "https://www.lendingtree.com"
add_company "Amazon" "https://www.amazon.com"
