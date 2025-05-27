FROM opensuse/leap:15.4

RUN zypper refresh && \
    zypper install -y haproxy && \
    zypper clean -a

COPY haproxy.cfg /etc/haproxy/haproxy.cfg

EXPOSE 80

CMD ["haproxy", "-f", "/etc/haproxy/haproxy.cfg", "-db"]

