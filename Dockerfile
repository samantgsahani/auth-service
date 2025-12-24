## Dockerfile - 1 - Creating Docker Images
FROM openjdk:18.0-slim
COPY target/*.jar auth-service.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar","/auth-service.jar"]
