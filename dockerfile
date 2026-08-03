From maven:3.9.12-ibm-semeru-11-noble AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
ENTRYPOINT ["java", "-jar", "/app.jar"]

Run mvn -DskipTests package

FROM amazoncorretto:21-jdk
WORKDIR /app
COPY --from=builder /app/target/*.jar /app/app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]




