# Use lightweight JDK image
FROM openjdk:17-jdk-slim

# Set the working directory
WORKDIR /app

# Copy the jar file into the image
COPY build/libs/twitter-service-registry-0.0.1-SNAPSHOT-plain.jar app.jar

# Run the jar file
ENTRYPOINT ["java", "-jar", "app.jar"]