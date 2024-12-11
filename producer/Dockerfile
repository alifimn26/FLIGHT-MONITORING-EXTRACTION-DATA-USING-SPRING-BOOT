# Use OpenJDK base image
FROM openjdk:17-jdk-slim

# Set working directory
WORKDIR /app

# Copy application jar into the image
COPY target/Template-MyClass-1.0-SNAPSHOT.jar weather-producer.jar

# Set default command to execute the jar
CMD ["java", "-jar", "weather-producer.jar"]
