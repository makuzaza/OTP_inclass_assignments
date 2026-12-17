# OTP2 Assignment 4 - SonarQube Setup

Installed SonarQube and SonarScanner locally, connected them to IntelliJ IDEA, and ran a first static code analysis on a small Maven project.

## Key deliverables

- SonarQube running locally at `http://localhost:9000`
- `sonar-project.properties` with project key `sonarqube-maria`
- `SONAR_TOKEN` stored as an environment variable (never in source files)
- Analysis run via `sonar-scanner` or `mvn clean verify sonar:sonar`
- SonarQube for IDE plugin in IntelliJ showing "No issues to display"
- Quality gate results visible on `localhost:9000/projects`

## How to run

```bash
# 1. Start SonarQube
# Windows: C:\sonarqube\bin\windows-x86-64\StartSonar.bat
# Open http://localhost:9000, log in (admin/admin), generate a token
# Store the token:
set SONAR_TOKEN=<your-token>

# 2. Run analysis — Option A (SonarScanner)
sonar-scanner

# Option B (Maven)
mvn clean verify sonar:sonar -Dsonar.projectKey=sonarqube-maria -Dsonar.token=%SONAR_TOKEN% -Dsonar.host.url=http://localhost:9000

# 3. View results at http://localhost:9000/projects
```
