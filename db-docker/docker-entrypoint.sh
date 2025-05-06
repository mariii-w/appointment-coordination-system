#!/bin/bash
# Check if the PGDATA directory exists and initialize the database if necessary
if [ ! -s "$PGDATA/PG_VERSION" ]; then
    echo "Initializing PostgreSQL database..."
    initdb -D "$PGDATA"
fi

# Start PostgreSQL server
exec postgres "$@"

