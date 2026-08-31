FROM amazoncorretto:8

WORKDIR /app

COPY target/jenkins-maven-docker-1.0-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
