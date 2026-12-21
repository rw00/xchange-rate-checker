FROM maven:3.10.3-eclipse-temurin-21 AS builder
RUN mkdir /app-files
WORKDIR /app-files
COPY . /app-files
RUN chmod +x mvnw
RUN ./mvnw clean verify

FROM eclipse-temurin:21.0.13_9-jre-alpine
RUN addgroup -S app && adduser -S -G app app
COPY --chown=app:app --from=builder /app-files/target/xchange-rate-checker-*.jar /app/xchange-rate-checker-app-1.0.0.jar
USER app
ENTRYPOINT ["java", "-jar", "-Dspring.profiles.active=live", "/app/xchange-rate-checker-app-1.0.0.jar"]
