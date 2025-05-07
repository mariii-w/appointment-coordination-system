#!/bin/bash

# Ensure the data directory has the correct ownership
chown -R postgres:postgres "$PGDATA"

# Initialize the database if it hasn't been initialized yet
if [ ! -s "$PGDATA/PG_VERSION" ]; then
    echo "Initializing PostgreSQL database..."
    initdb -D "$PGDATA"
    
    # Set password for the postgres user (change 'mysecretpassword' to your preferred password)
    echo "Setting password for postgres user..."
    su - postgres -c "psql -U postgres -c \"ALTER USER postgres PASSWORD 'mysecretpassword';\""
fi

# Start PostgreSQL
exec postgres -D "$PGDATA" -n


