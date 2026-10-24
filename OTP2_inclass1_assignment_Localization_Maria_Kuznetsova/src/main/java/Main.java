import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("Select language / Valitse kieli / Välj språk / 言語を選択:");
        System.out.println("1. English");
        System.out.println("2. Finnish (Suomi)");
        System.out.println("3. Swedish (Svenska)");
        System.out.println("4. Japanese (日本語)");
        System.out.print("Enter choice (1-4): ");

        Scanner scanner = new Scanner(System.in);
        int choice = scanner.hasNextInt() ? scanner.nextInt() : 1;

        Locale locale;
        switch (choice) {
            case 2: locale = new Locale("fi", "FI"); break;
            case 3: locale = new Locale("sv", "SE"); break;
            case 4: locale = new Locale("ja", "JP"); break;
            default: locale = new Locale("en", "US"); break;
        }

        ResourceBundle bundle = ResourceBundle.getBundle("MessagesBundle", locale);
        TemperatureConverter converter = new TemperatureConverter();

        System.out.println();
        System.out.println(bundle.getString("app.welcome"));
        System.out.println(bundle.getString("app.demo.line1"));
        System.out.println(bundle.getString("app.fahrenheit.label") + " 100°F = " + converter.fahrenheitToCelsius(100) + "°C");
        System.out.println(bundle.getString("app.celsius.label") + " 0°C = " + converter.celsiusToFahrenheit(0) + "°F");

        double testTemp = -45.0;
        String extremeResult = converter.isExtremeTemperature(testTemp)
                ? bundle.getString("app.extreme.true")
                : bundle.getString("app.extreme.false");
        System.out.println(testTemp + "°C: " + extremeResult);

        scanner.close();
    }
}
