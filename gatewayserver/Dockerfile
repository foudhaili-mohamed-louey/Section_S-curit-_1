FROM eclipse-temurin:21-jre-alpine
RUN apk --no-cache add curl
WORKDIR /app
COPY target/gatewayserver-0.0.1-SNAPSHOT.jar gatewayserver-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java", "-jar", "gatewayserver-0.0.1-SNAPSHOT.jar"]
