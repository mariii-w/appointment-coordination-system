#!/bin/bash

# Ensure the data directory has the correct ownership
chown -R postgres:postgres "$PGDATA"

# Initialize the database if it's not already initialized
if [ ! -s "$PGDATA/PG_VERSION" ]; then
    echo "Initializing PostgreSQL database..."
    initdb -D "$PGDATA"
    
    # Create log directory for PostgreSQL
    mkdir -p "$PGDATA/log"
    chown -R postgres:postgres "$PGDATA/log"

    # Set password for the postgres user (via ALTER after startup)
    echo "Database initialized."
else
    echo "PostgreSQL database already initialized."
fi

# Ensure log directory always exists (even in reused volumes)
mkdir -p "$PGDATA/log"
chown -R postgres:postgres "$PGDATA/log"

# Start PostgreSQL and create the appointmentdb if it doesn't exist
echo "Starting PostgreSQL with logging to stdout..."

# Connect to PostgreSQL and create the appointmentdb if it doesn't exist
psql -U postgres -tc "SELECT 1 FROM pg_database WHERE datname = 'appointmentdb'" | grep -q 1 || \
    psql -U postgres -c "CREATE DATABASE appointmentdb;"

# Start PostgreSQL and send logs to stdout
exec postgres -D "$PGDATA" -c logging_collector=off -c log_destination=stderr

