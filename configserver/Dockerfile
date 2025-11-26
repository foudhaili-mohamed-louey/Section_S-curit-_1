FROM eclipse-temurin:21-jre-alpine
RUN apk --no-cache add curl
WORKDIR /app
COPY target/configserver-0.0.1-SNAPSHOT.jar configserver-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java", "-jar", "configserver-0.0.1-SNAPSHOT.jar"]
