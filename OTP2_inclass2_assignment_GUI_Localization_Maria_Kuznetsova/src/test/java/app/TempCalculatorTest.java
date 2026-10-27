package app;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TempCalculatorTest {

    private TempCalculator calc;

    @BeforeEach
    void setUp() {
        calc = new TempCalculator();
    }

    @Test
    void testCelsiusToFahrenheit() {
        assertEquals(32.0,  calc.celsiusToFahrenheit(0),    0.001);
        assertEquals(212.0, calc.celsiusToFahrenheit(100),  0.001);
        assertEquals(-40.0, calc.celsiusToFahrenheit(-40),  0.001);
    }

    @Test
    void testFahrenheitToCelsius() {
        assertEquals(0.0,   calc.fahrenheitToCelsius(32),   0.001);
        assertEquals(100.0, calc.fahrenheitToCelsius(212),  0.001);
        assertEquals(-40.0, calc.fahrenheitToCelsius(-40),  0.001);
    }

    @Test
    void testCelsiusToKelvin() {
        assertEquals(273.15, calc.celsiusToKelvin(0),   0.001);
        assertEquals(373.15, calc.celsiusToKelvin(100), 0.001);
    }

    @Test
    void testConvertToCelsius_fromCelsius() {
        assertEquals(25.0, calc.convertToCelsius(25.0, "Celsius"), 0.001);
    }

    @Test
    void testConvertToCelsius_fromFahrenheit() {
        assertEquals(0.0,   calc.convertToCelsius(32.0,  "Fahrenheit"), 0.001);
        assertEquals(100.0, calc.convertToCelsius(212.0, "Fahrenheit"), 0.001);
    }

    @Test
    void testConvertToCelsius_fromKelvin() {
        assertEquals(0.0,   calc.convertToCelsius(273.15, "Kelvin"), 0.001);
        assertEquals(26.85, calc.convertToCelsius(300.0,  "Kelvin"), 0.001);
    }

    @Test
    void testValidateInputs_belowAbsoluteZero() {
        assertThrows(IllegalArgumentException.class, () -> calc.validateInputs(-300.0));
    }

    @Test
    void testValidateInputs_valid() {
        assertDoesNotThrow(() -> calc.validateInputs(100.0));
        assertDoesNotThrow(() -> calc.validateInputs(-273.15));
    }

    @Test
    void testConvertToCelsius_unknownUnit() {
        assertThrows(IllegalArgumentException.class, () -> calc.convertToCelsius(100.0, "Unknown"));
    }
}
