FROM opensuse/leap:15.5

ENV TERM=xterm
ENV PGDATA=/var/lib/pgsql/data

RUN zypper refresh && \
    zypper install -y postgresql-server postgresql postgresql-contrib && \
    zypper clean

RUN if ! getent group postgres > /dev/null; then \
    groupadd -g 26 postgres; \
    fi && \
    if ! id -u postgres > /dev/null 2>&1; then \
    useradd -r -u 26 -g postgres postgres; \
    fi && \
    mkdir -p "$PGDATA" /run/postgresql && \
    chown -R postgres:postgres "$PGDATA" /run/postgresql && \
    chmod 700 "$PGDATA" /run/postgresql

COPY docker-entrypoint.sh /usr/local/bin/
RUN chmod +x /usr/local/bin/docker-entrypoint.sh

EXPOSE 5432

USER postgres

ENTRYPOINT ["/usr/local/bin/docker-entrypoint.sh"]
