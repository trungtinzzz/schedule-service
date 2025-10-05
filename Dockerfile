FROM gradle:8.14.2-jdk17 AS builder
WORKDIR /app
COPY build.gradle settings.gradle ./
RUN gradle dependencies --no-daemon

COPY src src
RUN gradle build -x test --no-daemon --info

FROM openjdk:17-jdk-slim
WORKDIR /app
COPY --from=builder /app/build/libs/schedule-svc-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 7002
CMD ["java", "-jar", "app.jar"]