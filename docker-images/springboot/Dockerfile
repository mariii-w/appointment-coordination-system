# Build the Spring Boot app
FROM maven:3.8.8-eclipse-temurin-17 AS builder
WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# Stage 2: Runtime image with OpenJDK on openSUSE
FROM opensuse/leap:latest

RUN zypper refresh && \
    zypper install -y java-17-openjdk && \
    zypper clean -a

WORKDIR /app

COPY --from=builder /app/target/*.jar ./app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
