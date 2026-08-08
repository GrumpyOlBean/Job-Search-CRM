#!/usr/bin/env bash
set -euo pipefail

URL_BASE="http://localhost:8080/api"
URL_COMPANY="/companies"
URL_RECRUITER="/recruiters"
URL_COMPANY_RECRUITER="/companies/1/recruiters"
URL_COMPANY_RECRUITER_EXISTING="/companies/3/recruiters/1"

add_company() {
  local name="$1"
  local website="$2"

  curl -s -X POST "$URL_BASE$URL_COMPANY" \
    -H "Content-Type: application/json" \
    -d "{\"name\":\"${name}\",\"website\":\"${website}\"}"
  echo "  -> Added: $name"
}

add_recruiter() {
  local name="$1"
  local website="$2"

  curl -s -X POST "$URL_BASE$URL_RECRUITER" \
    -H "Content-Type: application/json" \
    -d "{\"name\":\"${name}\",\"email\":\"${website}\"}"
  echo "  -> Added: $name"
}

add_recruiter_to_company() {
    local name="$1"
    local email="$2"

    curl -s -X POST "$URL_BASE$URL_COMPANY_RECRUITER" \
        -H "Content-Type: application/json" \
        -d "{\"name\":\"${name}\",\"email\":\"${email}\"}"

    echo "  -> Added recruiter $name to company"
}

add_existing_recruiter_to_company() {
  curl -s -X PUT "$URL_BASE$URL_COMPANY_RECRUITER_EXISTING" \
  echo "  -> Added existing recruiter to company"
}

# --- Add your companies below ---
add_company "Google" "https://www.google.com"
add_company "Microsoft" "https://www.microsoft.com"
add_company "LendingTree" "https://www.lendingtree.com"
add_company "Amazon" "https://www.amazon.com"

# --- Add your recruiters below ---
add_recruiter "Amanda" "amanda@email.com"
add_recruiter "Jon" "jon@email.com"
add_recruiter "Tim" "tim@email.com"
add_recruiter "Rose" "rose@email.com"

# --- Add your recruiters to companies below ---
add_recruiter_to_company "Jonathan" "jonathon@email.com"
add_recruiter_to_company "Jacobson" "jacobson@email.com"

# --- Add your existing recruiters to companies below ---
add_existing_recruiter_to_company
