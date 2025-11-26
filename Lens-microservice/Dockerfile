FROM eclipse-temurin:21-jre-alpine
RUN apk --no-cache add curl
WORKDIR /app
COPY target/Lens-microservice-0.0.1-SNAPSHOT.jar Lens-microservice-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java", "-jar", "Lens-microservice-0.0.1-SNAPSHOT.jar"]
