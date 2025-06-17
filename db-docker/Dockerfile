FROM opensuse/leap:15.5

ENV TERM=xterm
ENV PGDATA=/var/lib/pgsql/data

# Create postgres user with fixed UID and GID
RUN groupadd -g 486 postgres && \
    useradd -u 499 -g 486 -d /var/lib/pgsql -s /bin/bash postgres

RUN zypper refresh && \
    zypper install -y postgresql-server postgresql postgresql-contrib && \
    zypper clean

RUN mkdir -p "$PGDATA" /run/postgresql && \
    chown -R 499:486 /var/lib/pgsql /run/postgresql

COPY docker-entrypoint.sh /usr/local/bin/
RUN chmod +x /usr/local/bin/docker-entrypoint.sh

EXPOSE 5432

USER postgres
ENTRYPOINT ["/usr/local/bin/docker-entrypoint.sh"]
