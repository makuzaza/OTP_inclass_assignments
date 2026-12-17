# OTP1 Assignment 5 - JavaFX GUI + MariaDB Database

Converted the Temperature Converter into a JavaFX desktop application backed by a MariaDB database.

## Key deliverables

- JavaFX UI: temperature input, unit selector (Celsius / Fahrenheit / Kelvin), convert button, result label, and a history table
- MariaDB schema with two related tables: `temperature_unit` and `temp_record`
- DAO layer (`TempRecordDAO`, `TemperatureUnitDAO`) for database interaction
- JUnit 5 tests for all logic classes and DAO layer (DB tests skip gracefully when the database is unreachable)
- JaCoCo coverage (GUI entry points `Main` and `Launcher` excluded from metrics)
- Jenkinsfile pipeline deploying the image to `makuza/temperature-converter-javafx`
- Dockerfile with X11 / JavaFX runtime support for headless container execution via XLaunch

## How to run

```bash
# Start MariaDB first, then:
mvn clean javafx:run
```

## Docker Hub Image

[https://hub.docker.com/r/makuza/temperature-converter-javafx](https://hub.docker.com/r/makuza/temperature-converter-javafx)

## Code Coverage Report

This is a JaCoCo test coverage report for the project. It shows almost 100% coverage for lines, branches, and methods.
🔗 [https://users.metropolia.fi/~marikuz/OTP1/jacoco/index.html](https://users.metropolia.fi/~marikuz/OTP1/jacoco/index.html)
