FROM eclipse-temurin:17-jre-focal
ARG JAR_FILE=target/*.jar
WORKDIR /app
COPY ${JAR_FILE} app/consumer1.jar
ENTRYPOINT ["java", "-jar", "app/consumer1.jar"]