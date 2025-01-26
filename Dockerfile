FROM eclipse-temurin:21-jre-alpine

ARG SPRING_PROFILE=default
ENV SPRING_PROFILES_ACTIVE=${SPRING_PROFILE}

WORKDIR /app
COPY target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"] 