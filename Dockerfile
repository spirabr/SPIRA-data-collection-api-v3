FROM openjdk:21-jdk-slim

WORKDIR /app

COPY . .

EXPOSE 8089

ENTRYPOINT ["java", "-jar", "target/backend-0.0.1-SNAPSHOT.jar"]
