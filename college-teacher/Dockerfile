# -------- Build stage ---------
FROM gradle:8.5-jdk17 AS build
WORKDIR /app

# Copy Gradle wrapper & build files first (better caching)
COPY gradlew .
COPY gradle gradle
COPY build.gradle settings.gradle ./
# Download dependencies (cached layer)
RUN chmod +x gradlew && ./gradlew dependencies --no-daemon

# Copy source code
COPY src src

# Build the application
RUN ./gradlew clean bootJar --no-daemon

# ---------- Runtime stage ----------
FROM eclipse-temurin:17-jre
WORKDIR /app

# Copy JAR from build stage
COPY --from=build /app/build/libs/*.jar teacher-service.jar

EXPOSE 8082
ENTRYPOINT ["java", "-jar", "teacher-service.jar"]