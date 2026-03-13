FROM maven:3.9.6-eclipse-temurin-21-jammy

WORKDIR /app

COPY . .

EXPOSE 8089

ENTRYPOINT ["java", "-jar", "target/backend-0.0.1-SNAPSHOT.jar"]
