# Use OpenJDK 17 as base image
FROM openjdk:17-jdk-slim

# Add metadata
#LABEL maintainer="yourname@example.com"

# Add JAR to container
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

# Run the JAR
ENTRYPOINT ["java", "-jar", "/app.jar"]
