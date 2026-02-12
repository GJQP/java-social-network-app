FROM gradle:9.3.1-jdk17-noble AS build

WORKDIR /app

COPY build.gradle.kts settings.gradle.kts ./
COPY gradle/ gradle/

COPY src/ src/

RUN gradle clean build --no-daemon

FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /app/build/classes/java/main /app/classes

CMD ["java", "-cp", "classes", "com.socialnetwork.infrastructure.SocialNetworkConsoleApp"]