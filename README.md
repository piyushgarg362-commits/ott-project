# Jenkins Maven Docker Pipeline

This project demonstrates a basic DevOps CI pipeline using:

- Git
- GitHub
- Jenkins
- Java
- Maven
- JUnit
- Docker
- Docker Hub

## Project Structure

src/
    main/
        java/
            com/
                devops/
                    App.java

    test/
        java/
            com/
                devops/
                    AppTest.java

Jenkinsfile
pom.xml
Dockerfile
docker-compose.yml
.gitignore
README.md

## Pipeline

GitHub
   ↓
Jenkins
   ↓
Checkout
   ↓
Maven Compile
   ↓
Unit Test
   ↓
Maven Package
   ↓
Docker Build
   ↓
Docker Push
   ↓
Docker Hub

## Maven Commands

Build:

mvn clean compile

Test:

mvn test

Package:

mvn package

## Docker Commands

Build image:

docker build -t jenkins-maven-docker .

Run container:

docker run -p 8080:8080 jenkins-maven-docker

## Jenkins

Jenkins reads the Jenkinsfile from GitHub and automatically executes the pipeline.

## Docker Hub

The Docker image is pushed to Docker Hub after the Maven build and unit tests successfully complete.
