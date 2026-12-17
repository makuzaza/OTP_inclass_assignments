# OTP1 Assignment 3 - Jenkins + Kelvin Conversion

Extended Assignment 2 with a new conversion function and connected the project to Jenkins.

## Key deliverables

- `kelvinToCelsius(double)` added - formula: `K - 273.15`
- New JUnit test for the Kelvin conversion
- Jenkins Freestyle project configured with GitHub SCM and JaCoCo post-build report
- Dockerfile to run the converter as a CLI application

## How to run

```bash
mvn clean test
```

## Code Coverage Report

This is a JaCoCo test coverage report for the project. It shows 100% coverage for lines, branches, and methods.
🔗 [https://users.metropolia.fi/~marikuz/OTP1/jacoco/index.html](https://users.metropolia.fi/~marikuz/OTP1/jacoco/index.html)
