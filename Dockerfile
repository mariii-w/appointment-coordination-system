FROM opensuse/leap:latest

RUN zypper refresh && \
    zypper install -y java-17-openjdk && \
    zypper clean -a

WORKDIR /app

COPY target/*.jar /app/app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
