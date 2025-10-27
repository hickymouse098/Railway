# Use official OpenJDK image
FROM openjdk:21-jdk-slim

# Set working directory
WORKDIR /app

# Copy Maven build files
COPY pom.xml .

# Copy the source code
COPY src ./src

# Compile the Java code using javac
RUN javac src/main/java/vit/adda/l1l1l2/railway/*.java

# Set the classpath and run the main class
CMD ["java", "-cp", "src/main/java", "vit.adda.l1l1l2.railway.Railway"]
