package app;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class TemperatureUnitDAOTest {

    @BeforeEach
    void checkDB() {
        try (Connection conn = DBConnection.getConnection()) {
            assumeTrue(conn != null, "DB not available, skipping tests.");
        } catch (SQLException e) {
            assumeTrue(false, "DB not available, skipping: " + e.getMessage());
        }
    }

    @Test
    void testGetAllUnits_notNull() {
        List<TemperatureUnit> units = new TemperatureUnitDAO().getAllUnits();
        assertNotNull(units);
    }

    @Test
    void testGetAllUnits_containsExpectedUnits() {
        List<TemperatureUnit> units = new TemperatureUnitDAO().getAllUnits();
        assertFalse(units.isEmpty(), "Expected at least one unit in temperature_unit table");
        List<String> names = units.stream().map(TemperatureUnit::getTypeName).toList();
        assertTrue(names.contains("Celsius"));
        assertTrue(names.contains("Fahrenheit"));
        assertTrue(names.contains("Kelvin"));
    }

    @Test
    void testGetAllUnits_localizedJapanese() {
        List<TemperatureUnit> units = new TemperatureUnitDAO().getAllUnits("ja");
        assertFalse(units.isEmpty());
        List<String> localizedNames = units.stream().map(TemperatureUnit::getLocalizedName).toList();
        assertTrue(localizedNames.contains("摂氏"),    "Expected Japanese name for Celsius");
        assertTrue(localizedNames.contains("華氏"),    "Expected Japanese name for Fahrenheit");
        assertTrue(localizedNames.contains("ケルビン"), "Expected Japanese name for Kelvin");
    }

    @Test
    void testGetAllUnits_localizedFinnish() {
        List<TemperatureUnit> units = new TemperatureUnitDAO().getAllUnits("fi");
        assertFalse(units.isEmpty());
        // All units must have a non-null description from Finnish translations
        assertTrue(units.stream().allMatch(u -> u.getDescription() != null));
    }

    @Test
    void testGetAllUnits_fallbackToEnglish() {
        // 'xx' is not a real language — COALESCE should fall back to English translations
        List<TemperatureUnit> units = new TemperatureUnitDAO().getAllUnits("xx");
        assertEquals(3, units.size(), "Fallback must still return all 3 units");
        List<String> names = units.stream().map(TemperatureUnit::getLocalizedName).toList();
        assertTrue(names.contains("Celsius"));
        assertTrue(names.contains("Fahrenheit"));
        assertTrue(names.contains("Kelvin"));
    }

    @Test
    void testGetAllUnits_descriptionNotNullForEnglish() {
        List<TemperatureUnit> units = new TemperatureUnitDAO().getAllUnits("en");
        assertTrue(units.stream().allMatch(u -> u.getDescription() != null && !u.getDescription().isEmpty()));
    }
}
