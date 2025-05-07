# Use openSUSE as the base image
FROM opensuse/leap:latest

# Install OpenJDK 17 and refresh repositories
RUN zypper refresh && \
    zypper install -y java-17-openjdk && \
    zypper clean -a  # Clean up unnecessary files to reduce image size

# Set the working directory inside the container
WORKDIR /app

# Copy the built JAR file from the host into the container
COPY target/cloud_computing-1.0.0.jar /app/cloud_computing-1.0.0.jar

# Expose the port your Spring Boot app will run on
EXPOSE 8080

# Command to run the JAR file
ENTRYPOINT ["java", "-jar", "/app/cloud_computing-1.0.0.jar"]
