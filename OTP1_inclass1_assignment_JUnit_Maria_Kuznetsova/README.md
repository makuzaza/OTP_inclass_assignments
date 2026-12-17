# OTP1 Assignment 1 - JUnit Testing

Create a `TemperatureConverter` class and verify it with JUnit 5 unit tests.

## Key deliverables

- `fahrenheitToCelsius(double)` - converts using `(f - 32) * 5 / 9`
- `celsiusToFahrenheit(double)` - converts using `(c * 9 / 5) + 32`
- `isExtremeTemperature(double)` - returns `true` below -40 °C or above 50 °C
- JUnit 5 test class covering all three methods with multiple inputs and edge cases

## How to run

```bash
mvn clean test
```
