# Multi-stage Dockerfile for Spring Boot Application on Render

# 1. Build stage
FROM eclipse-temurin:21-jdk-jammy AS build
WORKDIR /app

# Copy Maven wrapper and POM first
COPY pom.xml mvnw ./
COPY .mvn .mvn
RUN chmod +x mvnw

# Copy source code and build executable JAR
COPY src src
RUN ./mvnw clean package -DskipTests

# 2. Production Runtime stage
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

# Copy the built JAR from the build stage
COPY --from=build /app/target/app.jar app.jar

# Render passes the PORT environment variable dynamically
ENV PORT=8080
EXPOSE 8080

# Launch application binding to the assigned port
ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT} -jar app.jar"]
