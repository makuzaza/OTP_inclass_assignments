# OTP1 Assignment 4 - Jenkins Pipeline + Docker Hub

Replaced the Freestyle job with a declarative Jenkins pipeline and automated Docker image delivery.

## Key deliverables

- `Jenkinsfile` with stages: Checkout -> Build -> Test -> Code Coverage -> Publish Results -> Build Docker Image -> Push to Docker Hub
- Docker image pushed to `makuza/temperature-converter` on hub.docker.com
- Jenkins Pipeline project (SCM-triggered) reproduces the full CI/CD flow

## Docker Hub Image

[https://hub.docker.com/r/makuza/temperature-converter](https://hub.docker.com/r/makuza/temperature-converter)

## How to run

```bash
mvn clean test
# Or run via Docker:
docker pull makuza/temperature-converter
docker run --rm makuza/temperature-converter
```

## Code Coverage Report

This is a JaCoCo test coverage report for the project. It shows 100% coverage for lines, branches, and methods.
🔗 [https://users.metropolia.fi/~marikuz/OTP1/jacoco/index.html](https://users.metropolia.fi/~marikuz/OTP1/jacoco/index.html)
