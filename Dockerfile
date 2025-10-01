# Use a lightweight JRE image
FROM eclipse-temurin:19-jre

# Set working directory
WORKDIR /app

# Copy the JAR file from your local machine into the image
COPY docker/credit_simulator.jar credit_simulator.jar
COPY docker/file_inputs.txt file_inputs.txt
