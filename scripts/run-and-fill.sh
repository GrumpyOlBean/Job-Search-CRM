\#!/bin/bash

DIR="$(cd "$(dirname "$0")" && pwd)"
PARENT_DIR="$(dirname "$DIR")"
#echo $DIR
#echo $PARENT_DIR

echo "STARTING SPRING-BOOT"
cd "$PARENT_DIR/backend"
./mvnw spring-boot:run

echo "FILLING DATABASE"
cd "$DIR"
./fill-db.sh
