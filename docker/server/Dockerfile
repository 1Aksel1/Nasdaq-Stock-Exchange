FROM maven:3.6.0-jdk-10-slim AS builder

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src /app/src

RUN mvn  clean package

FROM openjdk:10-slim

WORKDIR /app

COPY --from=builder /app/target/ProjekatPDS-1.0-SNAPSHOT.jar /app/server.jar

EXPOSE 1337 7777

ENTRYPOINT ["java", "-jar", "/app/server.jar"]
