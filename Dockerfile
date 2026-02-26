# Build stage
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

# Copy pom files
COPY pom.xml .
COPY agent-core/pom.xml agent-core/
COPY agent-api/pom.xml agent-api/
COPY agent-plugins/pom.xml agent-plugins/
COPY agent-plugins/skill-hospital/pom.xml agent-plugins/skill-hospital/
COPY agent-plugins/skill-doctor/pom.xml agent-plugins/skill-doctor/
COPY agent-plugins/skill-bill/pom.xml agent-plugins/skill-bill/
COPY agent-plugins/skill-report/pom.xml agent-plugins/skill-report/
COPY agent-plugins/skill-record/pom.xml agent-plugins/skill-record/
COPY agent-plugins/skill-points/pom.xml agent-plugins/skill-points/
COPY agent-plugins/skill-archives/pom.xml agent-plugins/skill-archives/
COPY agent-plugins/skill-queue/pom.xml agent-plugins/skill-queue/
COPY agent-security/pom.xml agent-security/
COPY agent-observability/pom.xml agent-observability/
COPY agent-starter/pom.xml agent-starter/

# Download dependencies
RUN mvn dependency:go-offline -B

# Copy source code
COPY agent-core/src agent-core/src
COPY agent-api/src agent-api/src
COPY agent-plugins/src agent-plugins/src
COPY agent-plugins/skill-hospital/src agent-plugins/skill-hospital/src
COPY agent-plugins/skill-doctor/src agent-plugins/skill-doctor/src
COPY agent-plugins/skill-bill/src agent-plugins/skill-bill/src
COPY agent-plugins/skill-report/src agent-plugins/skill-report/src
COPY agent-plugins/skill-record/src agent-plugins/skill-record/src
COPY agent-plugins/skill-points/src agent-plugins/skill-points/src
COPY agent-plugins/skill-archives/src agent-plugins/skill-archives/src
COPY agent-plugins/skill-queue/src agent-plugins/skill-queue/src
COPY agent-security/src agent-security/src
COPY agent-observability/src agent-observability/src
COPY agent-starter/src agent-starter/src

# Build application
RUN mvn clean package -DskipTests -B

# Runtime stage
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Create non-root user
RUN addgroup -S appgroup && adduser -S appuser -G appgroup

# Copy JAR file
COPY --from=build /app/agent-starter/target/agent-starter-1.0.0-SNAPSHOT.jar app.jar

# Create plugins directory
RUN mkdir -p /app/plugins && chown -R appuser:appgroup /app

USER appuser

EXPOSE 8080

ENV JAVA_OPTS="-Xms256m -Xmx512m"
ENV SPRING_PROFILES_ACTIVE="prod"

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
