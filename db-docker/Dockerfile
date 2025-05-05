FROM opensuse/leap:latest

# Install PostgreSQL
RUN zypper refresh && \
    zypper install -y postgresql-server && \
    zypper clean

# Prepare data directory
RUN mkdir -p /var/lib/pgsql/data && \
    chown -R postgres:postgres /var/lib/pgsql

USER postgres

# Initialize the data directory
RUN /usr/bin/initdb --locale=en_US.UTF-8 -D /var/lib/pgsql/data

EXPOSE 5432

# Run PostgreSQL when container starts
CMD ["/usr/bin/postgres", "-D", "/var/lib/pgsql/data"]
