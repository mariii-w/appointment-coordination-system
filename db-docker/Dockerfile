FROM opensuse/leap:15.5

ENV TERM=xterm
ENV PGDATA=/var/lib/pgsql/data

# Install PostgreSQL and clean up the cache
RUN zypper refresh && \
    zypper install -y postgresql-server postgresql postgresql-contrib && \
    zypper clean

# Set up the data directory and fix permissions
RUN mkdir -p $PGDATA && chown -R postgres:postgres /var/lib/pgsql

# Ensure /run/postgresql directory exists and has proper permissions
RUN mkdir -p /run/postgresql && \
    chown -R postgres:postgres /run/postgresql

# Switch to postgres user to initialize the database
USER postgres
RUN /usr/bin/initdb --locale=en_US.UTF-8 -D $PGDATA

# Copy custom entrypoint script to the container and give it executable permissions
USER root
COPY docker-entrypoint.sh /usr/local/bin/
RUN chmod +x /usr/local/bin/docker-entrypoint.sh

# Expose PostgreSQL default port
EXPOSE 5432

# Switch to postgres user again for the entry point
USER postgres
ENTRYPOINT ["/usr/local/bin/docker-entrypoint.sh"]
