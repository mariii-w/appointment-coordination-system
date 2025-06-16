#!/bin/bash
set -e

if [ -f "$PGDATA/postmaster.pid" ]; then
    echo "Removing existing postmaster.pid file..."
    rm -f "$PGDATA/postmaster.pid"
fi

if [ ! -s "$PGDATA/PG_VERSION" ]; then
    echo "Initializing PostgreSQL database..."
    initdb -D "$PGDATA"

    echo "Modifying pg_hba.conf to allow connections from Docker networks in 172.16.0.0/12..."
    echo "host    all             all             172.16.0.0/12            trust" >> "$PGDATA/pg_hba.conf"
    echo "host    appointmentdb   postgres        10.244.0.0/16            trust" >> "$PGDATA/pg_hba.conf"


    echo "Modifying postgresql.conf to listen on all addresses..."
    echo "listen_addresses = '*'" >> "$PGDATA/postgresql.conf"
else
    echo "Database already initialized, reloading PostgreSQL config..."
    pg_ctl reload -D "$PGDATA" || echo "Could not reload PostgreSQL config, continuing..."
fi

echo "Starting PostgreSQL in background..."
pg_ctl -D "$PGDATA" -l "$PGDATA/logfile" start

echo "Waiting for PostgreSQL to be ready..."
until pg_isready -h localhost -p 5432; do
  sleep 2
done

if ! psql -U postgres -lqt | cut -d \| -f 1 | grep -qw appointmentdb; then
    echo "Creating 'appointmentdb' database..."
    createdb -U postgres appointmentdb
else
    echo "'appointmentdb' already exists."
fi

pg_ctl -D "$PGDATA" stop

echo "Starting PostgreSQL in foreground..."
exec postgres -D "$PGDATA" -c logging_collector=off -c log_destination=stderr -c listen_addresses='*'
