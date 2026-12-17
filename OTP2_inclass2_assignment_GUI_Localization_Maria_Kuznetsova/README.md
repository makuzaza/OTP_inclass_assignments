# OTP2 Assignment 2 - GUI Localization

Converted the console Temperature Converter into a **JavaFX** application with full GUI localization. The user selects a language from a dropdown and the entire interface switches at runtime, including right-to-left layout for Arabic.

## Key deliverables

- JavaFX GUI with FXML (`main.fxml`) and `MainController`
- Language selector: **English**, **Finnish**, **Swedish**, **Japanese**, **Arabic** (RTL layout for Arabic)
- 5 UTF-8 properties files via `MessagesBundle_xx.properties`
- MariaDB database with two related tables (`temperature_unit`, `temp_record`) accessed via DAO layer
- `deployment.yaml` for Kubernetes (minikube) deployment
- `Dockerfile` with X11 / JavaFX runtime support, tested via XMing
- `Jenkinsfile` pipeline: Checkout -> Build -> Test -> JaCoCo -> Docker Build -> Push to Docker Hub
- Tests: `TempCalculatorTest`, `TemperatureUnitTest`, `TempRecordTest`, `TemperatureUnitDAOTest`, `TempRecordDAOTest`, `DBConnectionTest`

## How to run

```bash
# Start MariaDB first, then:
mvn clean javafx:run

# Or via Docker (requires XMing/XLaunch on Windows):
docker run --rm -e DISPLAY=host.docker.internal:0.0 makuza/temperature-converter-gui-localization
```

## Docker Hub Image

[https://hub.docker.com/r/makuza/temperature-converter-gui-localization](https://hub.docker.com/r/makuza/temperature-converter-gui-localization)

## Code Coverage Report

This is a JaCoCo test coverage report for the project. It shows almost 100% coverage for lines, branches, and methods.
🔗 [https://users.metropolia.fi/~marikuz/OTP1/jacoco/index.html](https://users.metropolia.fi/~marikuz/OTP1/jacoco/index.html)
