# -------- Build Stage --------
FROM maven:3.9.8-eclipse-temurin-21 AS build
WORKDIR /app

# Copy all necessary files
COPY pom.xml .
COPY src ./src

# Run Maven build with offline mode and error details
RUN mvn dependency:go-offline && mvn clean package -DskipTests -e

# -------- Package Stage --------
FROM openjdk:21-jdk-slim
WORKDIR /app

# Copy the built JAR
COPY --from=build /app/target/blog-0.0.1-SNAPSHOT.jar ./blog-0.0.1-SNAPSHOT.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "blog-0.0.1-SNAPSHOT.jar"]