FROM eclipse-temurin:17-jre-focal
ARG JAR_FILE=target/*.jar
WORKDIR /app
COPY ${JAR_FILE} app/producer.jar
ENTRYPOINT ["java", "-jar", "app/producer.jar"]