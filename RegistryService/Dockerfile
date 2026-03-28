# Use OpenJDK base image
FROM eclipse-temurin:17-jre-alpine

# Set working directory inside container
WORKDIR /dockertest

# Copy jar file from target folder
COPY target/Class-0.0.1-SNAPSHOT.jar app.jar

# Expose application port
EXPOSE 2020

# Run the application
ENTRYPOINT ["java","-jar","app.jar"]