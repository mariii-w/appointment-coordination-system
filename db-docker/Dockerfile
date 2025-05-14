FROM opensuse/leap:15.5

ENV TERM=xterm
ENV PGDATA=/var/lib/pgsql/data

RUN zypper refresh && \
    zypper install -y postgresql-server postgresql postgresql-contrib && \
    zypper clean

RUN mkdir -p "$PGDATA" /run/postgresql && \
    chown -R postgres:postgres /var/lib/pgsql /run/postgresql

COPY docker-entrypoint.sh /usr/local/bin/
RUN chmod +x /usr/local/bin/docker-entrypoint.sh

EXPOSE 5432

USER postgres
ENTRYPOINT ["/usr/local/bin/docker-entrypoint.sh"]
