FROM --platform=linux/amd64 eclipse-temurin:17-jdk-alpine
LABEL maintainer="victoria@example.com"
COPY target/ingdeserviciosp2-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar", "/app.jar"]

