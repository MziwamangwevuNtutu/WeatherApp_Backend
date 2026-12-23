# ==========================================
# PHASE 1: THE BUILDER (Heavy lifting)
# ==========================================
# We use a 'maven' image because it has the tools to compile code.
# We name this stage 'build' so we can refer to it later.
FROM maven:3.9-eclipse-temurin-21 AS build

# Set the working directory inside this temporary container
WORKDIR /app

# 1. Copy only the pom.xml first.
# Docker caches layers. If dependencies haven't changed, it skips downloading them again.
COPY pom.xml .

# 2. Download dependencies (Optional but good practice for caching)
RUN mvn dependency:go-offline -B

# 3. Copy the actual source code
COPY src ./src

# 4. Build the JAR file (skipping tests to save time)
RUN mvn clean package -DskipTests


# ==========================================
# PHASE 2: THE RUNNER (Lightweight & Fast)
# ==========================================
# We start a fresh, clean image. We only need the JRE to run the app, not Maven.
# We use the standard Debian version for maximum compatibility.
FROM eclipse-temurin:21-jre

# Set the working directory in this new container
WORKDIR /app

# Copy the JAR file we made in the 'build' stage into this new container.
# The '*.jar' wildcard finds the file regardless of the version number in the name.
COPY --from=build /app/target/*.jar app.jar

# Tell Docker this app listens on port 8080
EXPOSE 8080

# The command that runs when the container starts
#ENTRYPOINT ["java", "-jar", "/app/app.jar"]
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=60", "-XX:+UseSerialGC", "-jar", "/app/app.jar"]