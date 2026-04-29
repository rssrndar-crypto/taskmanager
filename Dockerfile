FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN apt-get update && apt-get install -y maven && mvn -DskipTests clean package
EXPOSE 8080
CMD ["java", "-jar", "target/taskmanager-0.0.1-SNAPSHOT.jar"]
