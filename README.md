# OTP1 In-Class Assignments - Maria Kuznetsova

Individual in-class assignment repository for the Software Engineering Project 1 course (Sprint 1–4, Fall 2026).  
Each folder is a self-contained Maven project that builds on the previous one.

---

## Table of Contents

1. [Assignment Description](#1-assignment-description)
2. [Technologies & Tools Used](#2-technologies--tools-used)
3. [Design Approach & Implementation Method](#3-design-approach--implementation-method)
4. [Testing & Quality Assurance](#4-testing--quality-assurance)
5. [How to Run](#5-how-to-run)

---

## 1. Assignment Description

### Assignment 1 - JUnit Testing
**Folder:** `OTP1_inclass1_assignment_JUnit_Maria_Kuznetsova`

Create a `TemperatureConverter` class and verify it with JUnit 5 unit tests.

Key deliverables:
- `fahrenheitToCelsius(double)` - converts using `(f - 32) * 5 / 9`
- `celsiusToFahrenheit(double)` - converts using `(c * 9 / 5) + 32`
- `isExtremeTemperature(double)` - returns `true` below −40 °C or above 50 °C
- JUnit 5 test class covering all three methods with multiple inputs and edge cases

---

### Assignment 2 - JaCoCo Code Coverage
**Folder:** `OTP1_inclass2_assignment_JaCoCo_Maria_Kuznetsova`

Extend Assignment 1 by integrating the JaCoCo Maven plugin and generating an HTML coverage report.

Key deliverables:
- JaCoCo plugin added to `pom.xml`
- `mvn clean test` produces an HTML report at `target/site/jacoco/index.html`

---

### Assignment 3 - Jenkins + Kelvin Conversion
**Folder:** `OTP1_inclass3_assignment_Jenkins_Maria_Kuznetsova`

Extend Assignment 2 with a new conversion function and connect the project to Jenkins.

Key deliverables:
- `kelvinToCelsius(double)` added - formula: `K − 273.15`
- New JUnit test for the Kelvin conversion
- Jenkins Freestyle project configured with GitHub SCM and JaCoCo post-build report
- Dockerfile to run the converter as a CLI application

---

### Assignment 4 - Jenkins Pipeline + Docker Hub
**Folder:** `OTP1_inclass4_assignment_Docker_Maria_Kuznetsova`

Replace the Freestyle job with a declarative Jenkins pipeline and automate Docker image delivery.

Key deliverables:
- `Jenkinsfile` with stages: Checkout → Build → Test → Code Coverage → Publish Results → Build Docker Image → Push to Docker Hub
- Docker image pushed to `makuza/temperature-converter` on hub.docker.com
- Jenkins Pipeline project (SCM-triggered) reproduces the full CI/CD flow

---

### Assignment 5 - JavaFX GUI + MariaDB Database
**Folder:** `OTP1_inclass5_assignment_JavaFX_DB_Maria_Kuznetsova`

Convert the Temperature Converter into a JavaFX desktop application backed by a MariaDB database.

Key deliverables:
- JavaFX UI: temperature input, unit selector (Celsius / Fahrenheit / Kelvin), convert button, result label, and a history table
- MariaDB schema with two related tables: `temperature_unit` and `temp_record`
- DAO layer (`TempRecordDAO`, `TemperatureUnitDAO`) for database interaction
- JUnit 5 tests for all logic classes and DAO layer (DB tests skip gracefully when the database is unreachable)
- JaCoCo coverage (GUI entry points `Main` and `Launcher` excluded from metrics)
- Jenkinsfile pipeline deploying the image to `makuza/temperature-converter-javafx`
- Dockerfile with X11 / JavaFX runtime support for headless container execution via XLaunch

---

## 2. Technologies & Tools Used

| Category | Tool / Library | Version |
|---|---|---|
| Language | Java | 17 |
| Build system | Apache Maven | 3.9.6 |
| Unit testing | JUnit Jupiter | 5.10.2 |
| Code coverage | JaCoCo Maven Plugin | 0.8.11 – 0.8.12 |
| CI/CD | Jenkins | Freestyle + Declarative Pipeline |
| Containerisation | Docker / Docker Hub | Docker Desktop |
| GUI framework | JavaFX | 21 |
| Database | MariaDB | 10.x (via JDBC client 3.3.3) |
| IDE | IntelliJ IDEA | - |
| X server (Docker GUI) | XLaunch | - |

---

## 3. Design Approach & Implementation Method

### Core conversion logic

All assignments centre on a single responsibility: temperature unit conversion.  
The logic is kept in a plain Java class (`TemperatureConverter` / `TempCalculator`) with no external dependencies so it is easy to test in isolation.

Assignment 5 refactors this into a switch-expression inside `TempCalculator.convertToCelsius()`, normalising every unit to Celsius first and then re-converting to the target unit. Input validation (`temperature >= −273.15`) guards against physically impossible values and throws `IllegalArgumentException`.

### Architecture (Assignment 5)

A simple layered design separates concerns:

```
UI Layer      - Main.java (JavaFX programmatic layout)
Service Layer - TempCalculator.java (stateless conversion logic)
DAO Layer     - TempRecordDAO.java, TemperatureUnitDAO.java
Data Layer    - MariaDB (temperature_unit, temp_record tables)
Utility       - DBConnection.java (JDBC connection factory)
```

**Database schema:**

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

The `DBConnection` class reads the database host from the system property `db.host` (defaults to `localhost`), which allows the Docker image to point at `host.docker.internal` without code changes.

---

## 4. Testing & Quality Assurance

### Automated unit tests

| Assignment | Test class | Methods tested | Result |
|---|---|---|---|
| 1 | `TemperatureConverterTest` | `fahrenheitToCelsius`, `celsiusToFahrenheit`, `isExtremeTemperature` | All pass |
| 2 | `TemperatureConverterTest` | Same as above | All pass |
| 3 | `TemperatureConverterTest` | + `kelvinToCelsius` | All pass |
| 4 | `TemperatureConverterTest` | Same as Assignment 3 | All pass |
| 5 | `TempCalculatorTest` | `convertToCelsius` (all units), validation, unknown unit | All pass |
| 5 | `TemperatureUnitTest` | Getters, `toString` | All pass |
| 5 | `TempRecordTest` | Getters | All pass |
| 5 | `DBConnectionTest` | Connection validity | All pass* |
| 5 | `TemperatureUnitDAOTest` | Unit list retrieval | All pass* |
| 5 | `TempRecordDAOTest` | Save and retrieve | All pass* |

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

### Code coverage

JaCoCo reports for Assignments 1–4 show **100% line, branch, and method coverage** of the converter classes.  
Assignment 5 achieves **near-100% coverage** of the non-GUI classes; `Main.java` and `Launcher.java` are explicitly excluded from JaCoCo metrics via the plugin configuration in `pom.xml` and the Jenkinsfile, because JavaFX application lifecycle methods cannot be tested in a headless Maven build.

The published coverage report reflects the final Assignment 5 version (each iteration overwrote the previous report):  
https://users.metropolia.fi/~marikuz/OTP1/jacoco/index.html

---

## 5. How to Run

### Prerequisites

- JDK 17+
- Apache Maven 3.8+
- Docker Desktop (Assignments 3–5)
- MariaDB server (Assignment 5 - local or via Docker)
- XLaunch or another X server (to display the JavaFX UI from Docker)

---

### Assignments 1–4 (CLI, Maven)

```bash
# Navigate to the assignment folder, e.g.:
cd OTP1_inclass1_assignment_JUnit_Maria_Kuznetsova

# Compile and run all tests
mvn clean test

# View JaCoCo HTML report (Assignment 2+)
# Open: target/site/jacoco/index.html
```

---

### Assignment 5 - Run locally

**1. Start MariaDB and create the database:**

```sql
CREATE DATABASE temp_converter_db;
CREATE USER 'temp_user'@'localhost' IDENTIFIED BY 'temp_password';
GRANT ALL PRIVILEGES ON temp_converter_db.* TO 'temp_user'@'localhost';

USE temp_converter_db;

CREATE TABLE temperature_unit (
    id INT PRIMARY KEY AUTO_INCREMENT,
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

INSERT INTO temperature_unit (type_name) VALUES ('Celsius'), ('Fahrenheit'), ('Kelvin');
```

**2. Build and run:**

```bash
cd OTP1_inclass5_assignment_JavaFX_DB_Maria_Kuznetsova
mvn clean javafx:run
```

**3. Run tests only:**

```bash
mvn clean test
```

---

### Assignment 5 - Run via Docker

**1. Pull the image from Docker Hub:**

```bash
docker pull makuza/temperature-converter-javafx:latest
```

**2. Ensure MariaDB is running and reachable at `host.docker.internal`**, start XLaunch (Windows) with display `:0`, then run:

```bash
docker run --rm \
  -e DISPLAY=host.docker.internal:0.0 \
  makuza/temperature-converter-javafx:latest
```

---

### Jenkins pipeline (Assignments 4–5)

1. In Jenkins, create a **Pipeline** item.
2. Under *Pipeline > Definition*, select **Pipeline script from SCM**.
3. Set SCM to **Git** and enter the repository URL.
4. Set *Script Path* to `Jenkinsfile`.
5. Click **Build Now**.

The pipeline runs: Checkout → Build → Test → Code Coverage → Publish Reports → Build Docker Image → Push to Docker Hub.

**Stage View - Assignment 5 successful run:**

![Jenkins Stage View](images/jenkins.png)
