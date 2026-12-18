FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /project
COPY pom.xml .
COPY src/ src/
RUN mvn -B clean verify

FROM eclipse-temurin:17-jre AS runtime
WORKDIR /app
COPY --from=build /project/target/airbooking.jar /app/airbooking.jar
USER 10001
ENTRYPOINT ["java", "-jar", "/app/airbooking.jar"]
CMD ["Москва", "Казань", "2026-12-15", "price", "12A"]
