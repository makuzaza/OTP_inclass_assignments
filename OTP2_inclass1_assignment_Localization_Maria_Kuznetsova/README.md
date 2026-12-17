# OTP2 Assignment 1 - Localization Console

Extended the `TemperatureConverter` console app with internationalization (i18n): the user picks a language at startup and all output is displayed in that language using Java `ResourceBundle` properties files.

## Key deliverables

- `TemperatureConverter` class with `fahrenheitToCelsius`, `celsiusToFahrenheit`, `isExtremeTemperature`
- Language menu at startup: **English**, **Finnish**, **Swedish**, **Japanese**
- 4 UTF-8 properties files: `MessagesBundle_en_US`, `MessagesBundle_fi_FI`, `MessagesBundle_sv_SE`, `MessagesBundle_ja_JP`
- JUnit 5 tests for all converter methods with boundary and edge cases (-40, 50, -41, 51)
- JaCoCo coverage report (target: 100% line and branch coverage)
- `Dockerfile` to package and run as a container
- `Jenkinsfile` pipeline: Build -> Test -> JaCoCo -> Docker Build -> Push to Docker Hub

## How to run

```bash
mvn clean package
java -jar target/*.jar
# Select language 1-4 (EN / FI / SV / JA) when prompted
```

## Code Coverage Report

This is a JaCoCo test coverage report for the project. It shows almost 100% coverage for lines, branches, and methods.
🔗 [https://users.metropolia.fi/~marikuz/OTP2/jacoco/index.html](https://users.metropolia.fi/~marikuz/OTP2/jacoco/index.html)
