FROM openjdk:21
WORKDIR /app
COPY target/core-service-0.0.1.jar .
EXPOSE 8080
ENTRYPOINT ["java","-jar","core-service-0.0.1.jar"]