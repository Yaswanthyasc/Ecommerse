# Use an official OpenJDK runtime as a parent image
FROM maven:3.8.5-openjdk:17 AS build
COPY . .
RUN mvn clean package -DskipTests
FROM openjdk:17.0.1-jdk-slim

# Set the working directory inside the container

# Copy the jar file into the container
COPY --from=build /target/demo-0.0.1-SNAPSHOT.jar Mart.jar

# Expose the port your Spring Boot app runs on
EXPOSE 8080

# Run the jar file
ENTRYPOINT ["java", "-jar", "app.jar"]  