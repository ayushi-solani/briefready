FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /src

COPY . .

RUN mvn -q -DskipTests package

FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /src/target/briefready.jar app.jar

EXPOSE 80

CMD ["sh", "-c", "java -Dserver.port=${PORT:-80} -jar app.jar"]