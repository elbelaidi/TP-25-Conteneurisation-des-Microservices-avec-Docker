# Multi-stage Dockerfile for Voiture Service
# Stage 1: Builder - Compile the project
FROM maven:3.8.4-openjdk-17 AS builder
WORKDIR /app
COPY ./src ./src
COPY ./pom.xml .
RUN mvn clean package

# Stage 2: Runtime - Execute the JAR
FROM openjdk:17-jdk-alpine
VOLUME /tmp
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} voiture-service.jar
ENTRYPOINT ["java","-jar","/voiture-service.jar"]

