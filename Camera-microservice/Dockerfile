FROM eclipse-temurin:21-jre-alpine
RUN apk --no-cache add curl
WORKDIR /app
COPY target/Camera-microservice-0.0.1-SNAPSHOT.jar Camera-microservice-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java", "-jar", "Camera-microservice-0.0.1-SNAPSHOT.jar"]
