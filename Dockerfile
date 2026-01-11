FROM eclipse-temurin:21-jdk-alpine AS builder

WORKDIR /app

COPY todolist/gradlew .
COPY todolist/gradle gradle
COPY todolist/build.gradle todolist/settings.gradle ./
COPY todolist/src src

RUN chmod +x ./gradlew
RUN ./gradlew bootJar --no-daemon

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY --from=builder /app/build/libs/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]