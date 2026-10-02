package app;

public class TempCalculator {

    public void validateInputs(double value) {
        if (value < -273.15) throw new IllegalArgumentException("Temperature is below absolute zero.");
    }

    public double convertToCelsius(double input, String unit) {
        return switch (unit) {
            case "Celsius"    -> input;
            case "Fahrenheit" -> (input - 32) * 5.0 / 9.0;
            case "Kelvin"     -> input - 273.15;
            default -> throw new IllegalArgumentException("Unknown unit: " + unit);
        };
    }

    public double celsiusToFahrenheit(double c) { return c * 9.0 / 5.0 + 32; }
    public double fahrenheitToCelsius(double f) { return (f - 32) * 5.0 / 9.0; }
    public double celsiusToKelvin(double c)     { return c + 273.15; }
}
