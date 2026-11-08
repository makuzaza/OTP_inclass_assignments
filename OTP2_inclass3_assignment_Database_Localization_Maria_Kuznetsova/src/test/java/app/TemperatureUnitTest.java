package app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TemperatureUnitTest {

    @Test
    void testGetters() {
        TemperatureUnit unit = new TemperatureUnit(1, "Celsius");
        assertEquals(1, unit.getId());
        assertEquals("Celsius", unit.getTypeName());
    }

    @Test
    void testToString() {
        TemperatureUnit unit = new TemperatureUnit(2, "Fahrenheit");
        assertEquals("Fahrenheit", unit.toString());
    }

    @Test
    void testKelvin() {
        TemperatureUnit unit = new TemperatureUnit(3, "Kelvin");
        assertEquals(3, unit.getId());
        assertEquals("Kelvin", unit.getTypeName());
        assertEquals("Kelvin", unit.toString());
    }
}
