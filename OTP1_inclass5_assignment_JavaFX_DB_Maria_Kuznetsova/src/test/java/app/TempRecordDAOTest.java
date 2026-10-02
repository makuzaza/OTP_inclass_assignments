package app;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class TempRecordDAOTest {

    private int celsiusUnitId = -1;

    @BeforeEach
    void checkDB() {
        try (Connection conn = DBConnection.getConnection()) {
            assumeTrue(conn != null, "DB not available, skipping tests.");
            List<TemperatureUnit> units = new TemperatureUnitDAO().getAllUnits();
            assumeTrue(!units.isEmpty(), "No units in DB, skipping tests.");
            celsiusUnitId = units.stream()
                    .filter(u -> "Celsius".equals(u.getTypeName()))
                    .findFirst()
                    .map(TemperatureUnit::getId)
                    .orElse(units.get(0).getId());
        } catch (SQLException e) {
            assumeTrue(false, "DB not available, skipping: " + e.getMessage());
        }
    }

    @Test
    void testSaveAndRetrieve() {
        TempRecordDAO dao = new TempRecordDAO();
        int countBefore = dao.getAllRecords().size();

        dao.save(100.0, 37.78, celsiusUnitId);

        List<TempRecord> records = dao.getAllRecords();
        assertEquals(countBefore + 1, records.size());
    }

    @Test
    void testGetAllRecords_notNull() {
        List<TempRecord> records = new TempRecordDAO().getAllRecords();
        assertNotNull(records);
    }

    @Test
    void testSavedRecord_hasCorrectValues() {
        TempRecordDAO dao = new TempRecordDAO();
        dao.save(212.0, 100.0, celsiusUnitId);

        TempRecord latest = dao.getAllRecords().get(0);
        assertEquals(212.0, latest.getInputValue(),  0.001);
        assertEquals(100.0, latest.getOutputValue(), 0.001);
    }
}
