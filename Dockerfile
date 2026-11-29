FROM maven:3.9.6-eclipse-temurin-21 AS buildstage 

WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre

WORKDIR /app

RUN useradd -r -s /bin/false appuser && mkdir -p /tmp/eventoscl/resumenes && chown -R appuser:appuser /app /tmp/eventoscl

COPY --from=buildstage --chown=appuser:appuser /app/target/eventoscl-0.0.1-SNAPSHOT.jar /app/app.jar

USER appuser

EXPOSE 8002

ENTRYPOINT ["java", "-jar", "/app/app.jar"]