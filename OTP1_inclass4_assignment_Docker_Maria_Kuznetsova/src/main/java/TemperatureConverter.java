public class TemperatureConverter {
    public double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public double kelvinToCelsius(double kelvin) {
        return kelvin - 273.15;
    }

    public boolean isExtremeTemperature(double celsius) {
        return celsius < -40 || celsius > 50;
    }

    public static void main(String[] args) {
        TemperatureConverter converter = new TemperatureConverter();
        System.out.println("100°F = " + converter.fahrenheitToCelsius(100) + "°C");
        System.out.println("0°C = " + converter.celsiusToFahrenheit(0) + "°F");
        System.out.println("300K = " + converter.kelvinToCelsius(300) + "°C");
    }
}
