# Stage 1: Build the JAR file
FROM maven:3.9.5-amazoncorretto-17 AS build
# Set the current working directory inside the container
WORKDIR /app
# Copy the pom.xml file to download dependencies first (improves cache performance)
COPY pom.xml .
# Download dependencies
RUN mvn dependency:go-offline
# Copy the rest of the source code
COPY src ./src
# Build the project (will create the JAR in target/)
RUN mvn clean package -DskipTests

# Stage 2: Create the final, smaller runtime image
FROM amazoncorretto:17-alpine-jdk
# Set the port the application will run on
EXPOSE 8080
# Set the working directory
WORKDIR /app
# Copy the built JAR file from the 'build' stage
COPY --from=build /app/target/*.jar app.jar
# The command to run the application when the container starts
ENTRYPOINT ["java", "-jar", "app.jar"]
