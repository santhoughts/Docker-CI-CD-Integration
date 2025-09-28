# Base image with Maven + JDK
FROM maven:3.9.11-eclipse-temurin-11-alpine

# Set working directory
WORKDIR /app

# Copy pom.xml first to cache dependencies
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src
COPY testng.xml ./testng.xml

# Default command: run tests with Chrome (can override with -Dbrowser)
CMD ["mvn", "test", "-DsuiteXmlFile=testng.xml", "-Dbrowser=chrome"]
