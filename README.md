# OTP1 & OTP2 In-Class Assignments - Maria Kuznetsova

Individual in-class assignment repository for the **Software Engineering Project 1** (OTP1) and **Software Engineering Project 2** (OTP2) courses (Sprint 1–5, Fall 2026).  
Each folder is a self-contained Maven project that builds on the previous one.

---

## Table of Contents

**OTP1**
1. [Assignment 1 - JUnit Testing](#assignment-1---junit-testing)
2. [Assignment 2 - JaCoCo Code Coverage](#assignment-2---jacoco-code-coverage)
3. [Assignment 3 - Jenkins + Kelvin Conversion](#assignment-3---jenkins--kelvin-conversion)
4. [Assignment 4 - Jenkins Pipeline + Docker Hub](#assignment-4---jenkins-pipeline--docker-hub)
5. [Assignment 5 - JavaFX GUI + MariaDB Database](#assignment-5---javafx-gui--mariadb-database)

**OTP2**
6. [OTP2 Assignment 1 - Localization Console](#otp2-assignment-1---localization-console)
7. [OTP2 Assignment 2 - GUI Localization](#otp2-assignment-2---gui-localization)
8. [OTP2 Assignment 3 - Database Localization](#otp2-assignment-3---database-localization)
9. [OTP2 Assignment 4 - SonarQube Setup](#otp2-assignment-4---sonarqube-setup)
10. [OTP2 Assignment 5 - RTL BMI Calculator + SonarQube Pipeline](#otp2-assignment-5---rtl-bmi-calculator--sonarqube-pipeline)

**Reference**
- [Technologies & Tools Used](#2-technologies--tools-used)
- [Design Approach & Implementation Method](#3-design-approach--implementation-method)
- [Testing & Quality Assurance](#4-testing--quality-assurance)
- [How to Run](#5-how-to-run)

---

## 1. Assignment Description

---

### OTP1 Assignments

### Assignment 1 - JUnit Testing
**Folder:** [OTP1_inclass1_assignment_JUnit_Maria_Kuznetsova](./OTP1_inclass1_assignment_JUnit_Maria_Kuznetsova)

Create a `TemperatureConverter` class and verify it with JUnit 5 unit tests.

Key deliverables:
- `fahrenheitToCelsius(double)` - converts using `(f - 32) * 5 / 9`
- `celsiusToFahrenheit(double)` - converts using `(c * 9 / 5) + 32`
- `isExtremeTemperature(double)` - returns `true` below −40 °C or above 50 °C
- JUnit 5 test class covering all three methods with multiple inputs and edge cases

---

### Assignment 2 - JaCoCo Code Coverage
**Folder:** [OTP1_inclass2_assignment_JaCoCo_Maria_Kuznetsova](./OTP1_inclass2_assignment_JaCoCo_Maria_Kuznetsova)

Extend Assignment 1 by integrating the JaCoCo Maven plugin and generating an HTML coverage report.

Key deliverables:
- JaCoCo plugin added to `pom.xml`
- `mvn clean test` produces an HTML report at `target/site/jacoco/index.html`

---

### Assignment 3 - Jenkins + Kelvin Conversion
**Folder:** [OTP1_inclass3_assignment_Jenkins_Maria_Kuznetsova](./OTP1_inclass3_assignment_Jenkins_Maria_Kuznetsova)

Extend Assignment 2 with a new conversion function and connect the project to Jenkins.

Key deliverables:
- `kelvinToCelsius(double)` added - formula: `K − 273.15`
- New JUnit test for the Kelvin conversion
- Jenkins Freestyle project configured with GitHub SCM and JaCoCo post-build report
- Dockerfile to run the converter as a CLI application

---

### Assignment 4 - Jenkins Pipeline + Docker Hub
**Folder:** [OTP1_inclass4_assignment_Docker_Maria_Kuznetsova](./OTP1_inclass4_assignment_Docker_Maria_Kuznetsova)

Replace the Freestyle job with a declarative Jenkins pipeline and automate Docker image delivery.

Key deliverables:
- `Jenkinsfile` with stages: Checkout → Build → Test → Code Coverage → Publish Results → Build Docker Image → Push to Docker Hub
- Docker image pushed to `makuza/temperature-converter` on hub.docker.com
- Jenkins Pipeline project (SCM-triggered) reproduces the full CI/CD flow

---

### Assignment 5 - JavaFX GUI + MariaDB Database
**Folder:** [OTP1_inclass5_assignment_JavaFX_DB_Maria_Kuznetsova](./OTP1_inclass5_assignment_JavaFX_DB_Maria_Kuznetsova)

Convert the Temperature Converter into a JavaFX desktop application backed by a MariaDB database.

Key deliverables:
- JavaFX UI: temperature input, unit selector (Celsius / Fahrenheit / Kelvin), convert button, result label, and a history table
- MariaDB schema with two related tables: `temperature_unit` and `temp_record`
- DAO layer (`TempRecordDAO`, `TemperatureUnitDAO`) for database interaction
- JUnit 5 tests for all logic classes and DAO layer (DB tests skip gracefully when the database is unreachable)
- JaCoCo coverage (GUI entry points `Main` and `Launcher` excluded from metrics)
- Jenkinsfile pipeline deploying the image to `makuza/temperature-converter-javafx`
- Dockerfile with X11 / JavaFX runtime support for headless container execution via XLaunch

**Output:**

![Jenkins Stage View](images/jenkins.png)

---

### OTP2 Assignments

### OTP2 Assignment 1 - Localization Console
**Folder:** [OTP2_inclass1_assignment_Localization_Maria_Kuznetsova](./OTP2_inclass1_assignment_Localization_Maria_Kuznetsova)  
**Sprint:** SEP2 / Sprint 1

Extend the `TemperatureConverter` console app with internationalization (i18n): the user picks a language at startup and all output is displayed in that language using Java `ResourceBundle` properties files.

Key deliverables:
- `TemperatureConverter` class with `fahrenheitToCelsius`, `celsiusToFahrenheit`, `isExtremeTemperature`
- Language menu at startup: **English**, **Finnish**, **Swedish**, **Japanese**
- 4 UTF-8 properties files: `MessagesBundle_en_US`, `MessagesBundle_fi_FI`, `MessagesBundle_sv_SE`, `MessagesBundle_ja_JP`
- JUnit 5 tests for all converter methods with boundary and edge cases (−40, 50, −41, 51)
- JaCoCo coverage report (target: 100% line and branch coverage)
- `Dockerfile` to package and run as a container
- `Jenkinsfile` pipeline: Build → Test → JaCoCo → Docker Build → Push to Docker Hub

JaCoCo report: https://users.metropolia.fi/~marikuz/OTP2/jacoco/index.html

**Output:**

<img src="images/otp2_1_english.png" width="49%"> <img src="images/otp2_1_japanese.png" width="49%">

<img src="images/otp2_1_jacoco.png" width="49%"> <img src="images/otp2_1_jenkins.png" width="49%">

---

### OTP2 Assignment 2 - GUI Localization
**Folder:** [OTP2_inclass2_assignment_GUI_Localization_Maria_Kuznetsova](./OTP2_inclass2_assignment_GUI_Localization_Maria_Kuznetsova)  
**Sprint:** SEP2 / Sprint 5

Convert the console Temperature Converter into a **JavaFX** application with full GUI localization. The user selects a language from a dropdown and the entire interface switches at runtime, including right-to-left layout for Arabic.

Key deliverables:
- JavaFX GUI with FXML (`main.fxml`) and `MainController`
- Language selector: **English**, **Finnish**, **Swedish**, **Japanese**, **Arabic** (RTL layout for Arabic)
- 5 UTF-8 properties files via `MessagesBundle_xx.properties`
- MariaDB database with two related tables (`temperature_unit`, `temp_record`) accessed via DAO layer
- `deployment.yaml` for Kubernetes (minikube) deployment
- `Dockerfile` with X11 / JavaFX runtime support, tested via XMing
- `Jenkinsfile` pipeline: Checkout → Build → Test → JaCoCo → Docker Build → Push to Docker Hub
- Tests: `TempCalculatorTest`, `TemperatureUnitTest`, `TempRecordTest`, `TemperatureUnitDAOTest`, `TempRecordDAOTest`, `DBConnectionTest`

**Output:**

<img src="images/otp2_2_english.png" width="32%"> <img src="images/otp2_2_japanese.png" width="32%"> <img src="images/otp2_2_arabic.png" width="32%">

<img src="images/otp2_2_jacoco.png" width="49%"> <img src="images/otp2_2_jenkins.png" width="49%">

---

### OTP2 Assignment 3 - Database Localization
**Folder:** [OTP2_inclass3_assignment_Database_Localization_Maria_Kuznetsova](./OTP2_inclass3_assignment_Database_Localization_Maria_Kuznetsova)  
**Sprint:** SEP2 / Sprint 5 (follow-up)

Extend the GUI app so that unit names and descriptions shown in the UI are read from the **database** in the selected language rather than from `.properties` files. Static labels (buttons, titles) remain in ResourceBundle. Each language switch changes both layers simultaneously.

Key deliverables:
- Chosen DB localization approach: **Translation table** — `unit_translation(unit_id, lang, name, description)` linked by foreign key to a language-neutral base table; cleanest normalization, English fallback, no duplicated non-text data
- `init.sql` with measurement tables, unit/lookup data, and all translations for EN / FI / SV / JA / AR in `utf8mb4`
- DAO returns localized unit names for the selected language with English fallback
- Last 5 conversions (value, from unit, to unit, result, language, timestamp) saved and shown in GUI
- `deployment.yaml` for Kubernetes (application pod + MariaDB pod)
- JaCoCo coverage ≥ 80% line coverage of core logic, DAO fallback case tested
- `Jenkinsfile` pipeline: Build → Test → JaCoCo → Docker Build → Push to Docker Hub

**Output:**

<img src="images/otp2_3_english.png" width="32%"> <img src="images/otp2_3_japanese.png" width="32%"> <img src="images/otp2_3_arabic.png" width="32%">

<img src="images/otp2_3_jacoco.png" width="32%"> <img src="images/otp2_3_jenkins.png" width="32%"> <img src="images/otp2_3_minikube.png" width="32%">

---

### OTP2 Assignment 4 - SonarQube Setup
**Folder:** [OTP2_inclass4_assignment_SonarQube_Maria_Kuznetsova](./OTP2_inclass4_assignment_SonarQube_Maria_Kuznetsova)  
**Sprint:** SEP2 / Week 4

Install SonarQube and SonarScanner locally, connect them to IntelliJ IDEA, and run a first static code analysis on a small Maven project.

Key deliverables:
- SonarQube running locally at `http://localhost:9000`
- `sonar-project.properties` with project key `sonarqube-maria`
- `SONAR_TOKEN` stored as an environment variable (never in source files)
- Analysis run via `sonar-scanner` or `mvn clean verify sonar:sonar`
- SonarQube for IDE plugin in IntelliJ showing "No issues to display"
- Quality gate results visible on `localhost:9000/projects`

**Output:**

<img src="images/otp2_4_sonarqube.png" width="49%"> <img src="images/otp2_4_sonarqube_ide.png" width="49%">

---

### OTP2 Assignment 5 - RTL BMI Calculator + SonarQube Pipeline
**Folder:** [RTL_BMI_Solution_Instructions](./RTL_BMI_Solution_Instructions)  
**Sprint:** SEP2 / Week 5

Implement a JavaFX BMI Calculator with full RTL (right-to-left) language support and run a complete SonarQube + Jenkins CI/CD pipeline on it. The project demonstrates how to toggle the UI layout direction at runtime based on the selected locale.

Key deliverables:
- `BMICalculator` - BMI formula (`weight / (height/100)²`) and category classification (Underweight / Normal / Overweight / Obese)
- `LocalizationService` - loads `ResourceBundle` for the selected locale
- `BMIResultService` - formats the result message in the selected language
- `BMIController` - JavaFX controller wiring UI, localization, and RTL toggle
- 5 UTF-8 language bundles: **English**, **French**, **Farsi** (RTL), **Urdu** (RTL), **Vietnamese**
- RTL layout: `rootVBox.setNodeOrientation(RIGHT_TO_LEFT)` triggered automatically for `fa`, `ur`, `ar`, `he` locales via `Platform.runLater`
- `init.sql` + `docker-compose.yml` for database setup
- `Dockerfile` with X11 / JavaFX runtime support, tested via XMing
- `Jenkinsfile` pipeline: Checkout → Build → SonarQube Analysis → Build Docker Image → Push to Docker Hub
- `BMICalculatorTest` covering BMI calculation and category boundaries

**Output:**

<img src="images/otp2_5_sonarqube.png" width="49%"> <img src="images/otp2_5_jenkins.png" width="49%">

<img src="images/otp2_5_coverage.png" width="49%"> <img src="images/otp2_5_xlaunch.png" width="49%">

---

## 2. Technologies & Tools Used

| Category | Tool / Library | Version | Assignments |
|---|---|---|---|
| Language | Java | 17 | All |
| Build system | Apache Maven | 3.9.6 | All |
| Unit testing | JUnit Jupiter | 5.10.2 | All |
| Code coverage | JaCoCo Maven Plugin | 0.8.11 – 0.8.12 | OTP1 2–5, OTP2 1–3, OTP2 5 |
| CI/CD | Jenkins | Freestyle + Declarative Pipeline | OTP1 3–5, OTP2 1–3, OTP2 5 |
| Containerisation | Docker / Docker Hub | Docker Desktop | OTP1 3–5, OTP2 1–3, OTP2 5 |
| GUI framework | JavaFX | 21 | OTP1 5, OTP2 2–3, OTP2 5 |
| GUI layout | FXML | - | OTP2 2–3 |
| Database | MariaDB | 10.x (via JDBC client 3.3.3) | OTP1 5, OTP2 2–3, OTP2 5 |
| Localization | Java ResourceBundle | - | OTP2 1–3, OTP2 5 |
| Kubernetes | minikube | - | OTP2 2–3 |
| Static analysis | SonarQube + SonarScanner | 25.x | OTP2 4–5 |
| IDE | IntelliJ IDEA | - | All |
| X server (Docker GUI) | XLaunch / XMing | - | OTP1 5, OTP2 2–3, OTP2 5 |

---

## 3. Design Approach & Implementation Method

### Core conversion logic (OTP1 1–5, OTP2 1–3)

All OTP1 and OTP2 localization assignments centre on a single responsibility: temperature unit conversion.  
The logic is kept in a plain Java class (`TemperatureConverter` / `TempCalculator`) with no external dependencies so it is easy to test in isolation.

Assignment 5 / OTP2 2–3 refactor this into a switch-expression inside `TempCalculator.convertToCelsius()`, normalising every unit to Celsius first and then re-converting to the target unit. Input validation (`temperature >= −273.15`) guards against physically impossible values and throws `IllegalArgumentException`.

### Architecture (OTP1 5 / OTP2 2–3)

A simple layered design separates concerns:

```
UI Layer      - Main.java / MainController.java (JavaFX + FXML)
Service Layer - TempCalculator.java (stateless conversion logic)
DAO Layer     - TempRecordDAO.java, TemperatureUnitDAO.java
Data Layer    - MariaDB (temperature_unit, temp_record, unit_translation)
Utility       - DBConnection.java (JDBC connection factory)
```

**Database schema (OTP1 5 / OTP2 2):**

```sql
CREATE TABLE temperature_unit (
    id        INT PRIMARY KEY AUTO_INCREMENT,
    type_name VARCHAR(20) NOT NULL
);

CREATE TABLE temp_record (
    id           INT PRIMARY KEY AUTO_INCREMENT,
    input_value  DOUBLE NOT NULL,
    output_value DOUBLE NOT NULL,
    unit_id      INT NOT NULL,
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (unit_id) REFERENCES temperature_unit(id)
);
```

**OTP2 Assignment 3 — translation table extension:**

```sql
CREATE TABLE unit_translation (
    id          INT PRIMARY KEY AUTO_INCREMENT,
    unit_id     INT NOT NULL,
    lang        VARCHAR(5) NOT NULL,
    name        VARCHAR(50) NOT NULL,
    description VARCHAR(200),
    FOREIGN KEY (unit_id) REFERENCES temperature_unit(id)
);
```

The `DBConnection` class reads the database host from the system property `db.host` (defaults to `localhost`), which allows the Docker image to point at `host.docker.internal` without code changes.

### Localization approach (OTP2 1–3)

- **Static UI labels** (buttons, titles, placeholders) are stored in `MessagesBundle_xx.properties` files and loaded via Java `ResourceBundle`. Switching language reloads the FXML scene with the new bundle.
- **Dynamic data** (unit names, descriptions — OTP2 3 only) is read from the database using a DAO that queries `unit_translation` by `lang` column, with English fallback when a translation is missing.
- **RTL support** (OTP2 2–3, OTP2 5): the JavaFX scene's `NodeOrientation` is set to `RIGHT_TO_LEFT` when Arabic / Farsi / Urdu is selected and restored to `LEFT_TO_RIGHT` for all other languages, using `Platform.runLater` to ensure the scene is ready.

### BMI Calculator architecture (OTP2 5)

```
UI Layer      - HelloApplication.java / hello-view.fxml (JavaFX)
Controller    - BMIController.java (UI events, language switching, RTL toggle)
Service Layer - BMICalculator.java (formula + category), BMIResultService.java (formatted output)
Localization  - LocalizationService.java (ResourceBundle loader)
Data Layer    - MariaDB via init.sql + docker-compose.yml
```

RTL detection: `BMICalculator.isRTL(Locale)` checks `locale.getLanguage()` against `{"fa","ur","ar","he"}`.

### SonarQube integration (OTP2 4–5)

SonarQube runs locally at `http://localhost:9000`. The authentication token is stored in the `SONAR_TOKEN` environment variable and injected into the Jenkins pipeline via `withCredentials`. The `sonar-project.properties` file defines the project key, sources path, and compiled binaries path. The Jenkins stage runs `sonar-scanner` and waits for the quality gate result before proceeding to Docker build.

---

## 4. Testing & Quality Assurance

### Automated unit tests

| Assignment | Test class | Methods tested | Result |
|---|---|---|---|
| OTP1 1 | `TemperatureConverterTest` | `fahrenheitToCelsius`, `celsiusToFahrenheit`, `isExtremeTemperature` | All pass |
| OTP1 2 | `TemperatureConverterTest` | Same as above | All pass |
| OTP1 3 | `TemperatureConverterTest` | + `kelvinToCelsius` | All pass |
| OTP1 4 | `TemperatureConverterTest` | Same as OTP1 3 | All pass |
| OTP1 5 | `TempCalculatorTest` | `convertToCelsius` (all units), validation, unknown unit | All pass |
| OTP1 5 | `TemperatureUnitTest` | Getters, `toString` | All pass |
| OTP1 5 | `TempRecordTest` | Getters | All pass |
| OTP1 5 | `DBConnectionTest` | Connection validity | All pass* |
| OTP1 5 | `TemperatureUnitDAOTest` | Unit list retrieval | All pass* |
| OTP1 5 | `TempRecordDAOTest` | Save and retrieve | All pass* |
| OTP2 1 | `TemperatureConverterTest` | All converter methods + boundary edge cases | All pass |
| OTP2 2 | `TempCalculatorTest` | All conversion + input validation | All pass |
| OTP2 2 | `TemperatureUnitTest`, `TempRecordTest` | Getters | All pass |
| OTP2 2 | `TemperatureUnitDAOTest`, `TempRecordDAOTest`, `DBConnectionTest` | DAO + DB | All pass* |
| OTP2 3 | Same as OTP2 2 | + DAO language fallback to English | All pass* |
| OTP2 5 | `BMICalculatorTest` | BMI formula, category boundaries | All pass |

*Requires a running MariaDB instance.

**Key test cases:**

| Scenario | Input | Expected | Actual |
|---|---|---|---|
| Freezing point F→C | 32 °F | 0 °C | 0 °C |
| Boiling point F→C | 212 °F | 100 °C | 100 °C |
| Crossover point | −40 °F | −40 °C | −40 °C |
| Extreme temp detection | −50 °C | `true` | `true` |
| Normal temp detection | 20 °C | `false` | `false` |
| Kelvin to Celsius | 300 K | 26.85 °C | 26.85 °C |
| Below absolute zero | −300 °C | `IllegalArgumentException` | thrown |
| Unknown unit | "XYZ" | `IllegalArgumentException` | thrown |
| DB fallback (OTP2 3) | lang = "xx" | English name returned | English name returned |
| BMI normal (OTP2 5) | 70 kg / 175 cm | 22.86 → "Normal" | "Normal" |
| BMI obese (OTP2 5) | 100 kg / 160 cm | 39.06 → "Obese" | "Obese" |

### Code coverage

| Course | Assignments | Coverage |
|---|---|---|
| OTP1 | 1–4 | 100% line, branch, and method coverage of converter classes |
| OTP1 | 5 | Near-100% of non-GUI classes (`Main`, `Launcher` excluded) |
| OTP2 | 1 | 100% line and branch coverage of `TemperatureConverter` |
| OTP2 | 2–3 | Near-100% of non-GUI classes; DAO tests require live DB |
| OTP2 | 3 | ≥ 80% line coverage of core logic including fallback DAO case |
| OTP2 | 5 | Full coverage of `BMICalculator` via `BMICalculatorTest` |

`Main.java` and `Launcher.java` are excluded from JaCoCo metrics in all JavaFX assignments because JavaFX lifecycle methods cannot be tested in a headless Maven build.

Published coverage reports:
- OTP1: https://users.metropolia.fi/~marikuz/OTP1/jacoco/index.html
- OTP2: https://users.metropolia.fi/~marikuz/OTP2/jacoco/index.html

---

## 5. How to Run

### Prerequisites

- JDK 17+
- Apache Maven 3.8+
- Docker Desktop (OTP1 3–5, OTP2 1–3, OTP2 5)
- MariaDB server (OTP1 5, OTP2 2–3, OTP2 5 — local or via Docker)
- XLaunch / XMing (to display JavaFX GUI from Docker)
- SonarQube + SonarScanner (OTP2 4–5)
- minikube (OTP2 2–3 Kubernetes deployment)

---

### OTP1 Assignments 1–4 (CLI, Maven)

```bash
cd OTP1_inclass1_assignment_JUnit_Maria_Kuznetsova
mvn clean test
# View JaCoCo HTML report (Assignment 2+): target/site/jacoco/index.html
```

---

### OTP1 Assignment 5 / OTP2 Assignments 2–3 — Run locally

**1. Start MariaDB and create the database:**

```sql
CREATE DATABASE temp_converter_db;
CREATE USER 'temp_user'@'localhost' IDENTIFIED BY 'temp_password';
GRANT ALL PRIVILEGES ON temp_converter_db.* TO 'temp_user'@'localhost';
USE temp_converter_db;
-- OTP1 5 / OTP2 2: create tables manually (see Design section)
-- OTP2 3: run init.sql which includes the translation table
```

**2. Build and run:**

```bash
mvn clean javafx:run
```

**3. Run tests only:**

```bash
mvn clean test
```

---

### OTP2 Assignment 1 — Run console app

```bash
cd OTP2_inclass1_assignment_Localization_Maria_Kuznetsova
mvn clean package
java -jar target/*.jar
# Select language 1–4 (EN / FI / SV / JA) when prompted
```

---

### OTP2 Assignments 2–3 / OTP2 5 — Run via Docker

```bash
# Pull the image, then start XLaunch (Windows) with display :0
docker run --rm \
  -e DISPLAY=host.docker.internal:0.0 \
  makuza/temperature-converter-javafx:latest
```

---

### OTP2 Assignments 2–3 — Kubernetes (minikube)

```bash
minikube start
kubectl apply -f deployment.yaml
kubectl get pods
```

---

### OTP2 Assignment 4 — SonarQube analysis

```bash
# 1. Start SonarQube
# Windows: C:\sonarqube\bin\windows-x86-64\StartSonar.bat
# Open http://localhost:9000, log in (admin/admin), generate a token
# Store the token: set SONAR_TOKEN=<your-token>

# 2. From the project folder — Option A (SonarScanner)
cd OTP2_inclass4_assignment_SonarQube_Maria_Kuznetsova
sonar-scanner

# Option B (Maven)
mvn clean verify sonar:sonar \
  -Dsonar.projectKey=sonarqube-maria \
  -Dsonar.token=$SONAR_TOKEN \
  -Dsonar.host.url=http://localhost:9000

# 3. View results at http://localhost:9000/projects
```

---

### OTP2 Assignment 5 — RTL BMI Calculator via Docker + Jenkins

```bash
# Run via Docker (GUI via XMing)
cd RTL_BMI_Solution_Instructions
docker build -t bmi-rtl .
docker run --rm -e DISPLAY=host.docker.internal:0.0 bmi-rtl

# Or via docker-compose (includes DB)
docker-compose up
```

---

### Jenkins pipeline (OTP1 4–5 / OTP2 1–3, OTP2 5)

1. In Jenkins, create a **Pipeline** item.
2. Under *Pipeline > Definition*, select **Pipeline script from SCM**.
3. Set SCM to **Git** and enter the repository URL.
4. Set *Script Path* to `Jenkinsfile`.
5. Add `SONAR_TOKEN` as a Jenkins credential (OTP2 5).
6. Click **Build Now**.

The pipeline runs: Checkout → Build → Test → JaCoCo → SonarQube Analysis (OTP2 5) → Build Docker Image → Push to Docker Hub.
