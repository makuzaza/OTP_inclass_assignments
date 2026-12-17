# OTP2 Assignment 5 - RTL BMI Calculator + SonarQube Pipeline

Implement a JavaFX BMI Calculator with full RTL (right-to-left) language support and run a complete SonarQube + Jenkins CI/CD pipeline on it. The project demonstrates how to toggle the UI layout direction at runtime based on the selected locale.

## Key deliverables

- `BMICalculator` - BMI formula (`weight / (height/100)^2`) and category classification (Underweight / Normal / Overweight / Obese)
- `LocalizationService` - loads `ResourceBundle` for the selected locale
- `BMIResultService` - formats the result message in the selected language
- `BMIController` - JavaFX controller wiring UI, localization, and RTL toggle
- 5 UTF-8 language bundles: **English**, **French**, **Farsi** (RTL), **Urdu** (RTL), **Vietnamese**
- RTL layout: `rootVBox.setNodeOrientation(RIGHT_TO_LEFT)` triggered automatically for `fa`, `ur`, `ar`, `he` locales via `Platform.runLater`
- `init.sql` + `docker-compose.yml` for database setup
- `Dockerfile` with X11 / JavaFX runtime support, tested via XMing
- `Jenkinsfile` pipeline: Checkout -> Build -> SonarQube Analysis -> Build Docker Image -> Push to Docker Hub
- `BMICalculatorTest` covering BMI calculation and category boundaries

## How to run

```bash
# Run via Docker (requires XMing/XLaunch on Windows):
docker build -t bmi-rtl .
docker run --rm -e DISPLAY=host.docker.internal:0.0 bmi-rtl

# Or via docker-compose (includes DB):
docker-compose up
```

---

# Quick steps — toggle JavaFX UI between LTR and RTL

  - Short, copy-pasteable instructions to make your JavaFX UI mirror (RTL) or stay normal (LTR).

## 1. Structure your FXML rows with HBox
  - VBox alone won't mirror horizontal order. Put each label+field pair into an HBox:

```xml
<VBox fx:id="rootVBox" ...>
  <HBox spacing="10">
    <Label fx:id="lblWeight" minWidth="100" />
    <TextField fx:id="tfWeight" />
  </HBox>

  <HBox spacing="10">
    <Label fx:id="lblHeight" minWidth="100" />
    <TextField fx:id="tfHeight" />
  </HBox>

  <Button fx:id="btnCalculate" onAction="#onCalculateClick" />
  ...
</VBox>

```
## 2. Give the root container an fx:id and inject it in the controller
  - FXML top element must be addressable:

```java
@FXML private VBox rootVBox;
@FXML private TextField tfWeight, tfHeight;
@FXML private Label lblWeight, lblHeight, lblResult, lblLocalTime;

```

## 3. Add a method to apply direction (use Platform.runLater)
- Set NodeOrientation on the root container to flip the whole layout. Use Platform.runLater to ensure the scene is ready:

```java

import javafx.application.Platform;
import javafx.geometry.NodeOrientation;

private void applyTextDirection(Locale locale) {
    boolean isRTL = List.of("fa","ur","ar","he").contains(locale.getLanguage());

    Platform.runLater(() -> {
        if (rootVBox != null) {
            rootVBox.setNodeOrientation(isRTL ? NodeOrientation.RIGHT_TO_LEFT
                                             : NodeOrientation.LEFT_TO_RIGHT);
        }

        // Make text inside TextFields flow from right for RTL
        tfWeight.setNodeOrientation(isRTL ? NodeOrientation.RIGHT_TO_LEFT : NodeOrientation.LEFT_TO_RIGHT);
        tfHeight.setNodeOrientation(isRTL ? NodeOrientation.RIGHT_TO_LEFT : NodeOrientation.LEFT_TO_RIGHT);
    });
}

```
## 4. Call applyTextDirection(...) after loading locale strings
- When you change language (ResourceBundle), call the method so layout and text both update:

```java
private void setLanguage(Locale locale) {
    rb = ResourceBundle.getBundle("messages", locale);
    lblWeight.setText(rb.getString("weight"));
    lblHeight.setText(rb.getString("height"));
    btnCalculate.setText(rb.getString("calculate"));

    displayLocalTime(locale);
    applyTextDirection(locale);
}

```
## 5. If you want only text alignment (keep component order LTR)
- Do not change root node orientation. Instead set orientation or styles on individual controls:
```java
// keep layout LTR but right-align text inside controls
tfWeight.setNodeOrientation(NodeOrientation.RIGHT_TO_LEFT);
lblWeight.setNodeOrientation(NodeOrientation.RIGHT_TO_LEFT);

```

## 6. Ensure resource bundles and UTF-8 files exist
- If switching languages, have messages.properties and messages_fa.properties (saved as UTF-8) so labels update when locale changes.

## 7. Quick checklist / troubleshooting

  - Did you wrap label+field in HBox? ✅

  - Is rootVBox injected (fx:id + @FXML)? ✅

  - Are you calling applyTextDirection() after the scene is shown? Use Platform.runLater. ✅

  - Are your resource bundles present and in resources/? ✅
