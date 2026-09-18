import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TemperatureConverterTest {

    private TemperatureConverter temperatureConverter;

    @BeforeEach
    void setUp() {
        temperatureConverter = new TemperatureConverter();
    }

    @Test
    void testFahrenheitToCelsius() {
        assertEquals(0, temperatureConverter.fahrenheitToCelsius(32), 0.001);
        assertEquals(100, temperatureConverter.fahrenheitToCelsius(212), 0.001);
        assertEquals(-40, temperatureConverter.fahrenheitToCelsius(-40), 0.001);
    }

    @Test
    void testCelsiusToFahrenheit() {
        assertEquals(32, temperatureConverter.celsiusToFahrenheit(0), 0.001);
        assertEquals(212, temperatureConverter.celsiusToFahrenheit(100), 0.001);
        assertEquals(-40, temperatureConverter.celsiusToFahrenheit(-40), 0.001);
    }

    @Test
    void kelvinToCelsius() {
        assertEquals(0, temperatureConverter.kelvinToCelsius(273.15), 0.001);
        assertEquals(26.85, temperatureConverter.kelvinToCelsius(300), 0.001);
        assertEquals(-40, temperatureConverter.kelvinToCelsius(233.15), 0.001);
    }

    @Test
    void testIsExtremeTemperature() {
        assertFalse(temperatureConverter.isExtremeTemperature(32));
        assertFalse(temperatureConverter.isExtremeTemperature(-32));
        assertFalse(temperatureConverter.isExtremeTemperature(-40));
        assertFalse(temperatureConverter.isExtremeTemperature(50));
        assertFalse(temperatureConverter.isExtremeTemperature(0));
        assertTrue(temperatureConverter.isExtremeTemperature(-41));
        assertTrue(temperatureConverter.isExtremeTemperature(55));
    }
}