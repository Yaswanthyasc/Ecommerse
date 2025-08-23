# Stage 1: Build the application using Maven
FROM maven:3.8.5-openjdk-17 AS build

# Set working directory inside the build container
WORKDIR /app

# Copy all project files
COPY . .

# Build the project and skip tests
RUN mvn clean package -DskipTests

# Stage 2: Run the application using OpenJDK
FROM openjdk:17.0.1-jdk-slim

# Set working directory inside the runtime container
WORKDIR /app

# Copy the built jar file from the build stage
COPY --from=build /app/target/demo-0.0.1-SNAPSHOT.jar Mart.jar

# Expose the port your Spring Boot app runs on
EXPOSE 8080

# Run the jar file
ENTRYPOINT ["java", "-jar", "app.jar"]
