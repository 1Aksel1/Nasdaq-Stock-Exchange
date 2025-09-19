FROM maven:3.6.0-jdk-10-slim AS builder

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src /app/src

RUN mvn  clean package

FROM openjdk:10-slim

WORKDIR /app

COPY --from=builder /app/target/ProjekatPDS-1.0-SNAPSHOT.jar /app/client.jar

ENTRYPOINT ["java", "-jar", "/app/client.jar"]
