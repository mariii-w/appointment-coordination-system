FROM opensuse/leap:latest

RUN zypper refresh && \
    zypper install -y java-17-openjdk postgresql && \
    zypper clean -a  

WORKDIR /app

COPY target/cloud_computing-1.0.0.jar /app/cloud_computing-1.0.0.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/cloud_computing-1.0.0.jar"]
