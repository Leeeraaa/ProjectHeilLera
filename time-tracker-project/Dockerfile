FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /workspace
COPY pom.xml ./
COPY src/ src/
RUN mvn -B -ntp -DfailIfNoTests=true clean verify

FROM eclipse-temurin:17-jre AS runtime
WORKDIR /app
RUN groupadd --gid 10001 tracker && useradd --uid 10001 --gid tracker --no-create-home appuser && mkdir /app/data && chown 10001:10001 /app/data
COPY --from=build /workspace/target/time-tracker-1.0.0.jar /app/time-tracker.jar
VOLUME ["/app/data"]
USER 10001:10001
ENTRYPOINT ["java", "-Dfile.encoding=UTF-8", "-jar", "/app/time-tracker.jar"]
