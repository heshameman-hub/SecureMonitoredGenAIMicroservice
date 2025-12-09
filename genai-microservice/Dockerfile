FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app
COPY . .
RUN mvn -q -DskipTests package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /app/target/genai-microservice-1.0.0.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
