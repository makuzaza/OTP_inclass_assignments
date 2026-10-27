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
}
