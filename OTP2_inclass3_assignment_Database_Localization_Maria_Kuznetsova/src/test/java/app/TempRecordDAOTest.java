package app;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class TempRecordDAOTest {

    private int celsiusUnitId = -1;
    private int maxIdBefore = 0;

    @BeforeEach
    void setUp() {
        try (Connection conn = DBConnection.getConnection()) {
            assumeTrue(conn != null, "DB not available, skipping tests.");
            List<TemperatureUnit> units = new TemperatureUnitDAO().getAllUnits();
            assumeTrue(!units.isEmpty(), "No units in DB, skipping tests.");
            celsiusUnitId = units.stream()
                    .filter(u -> "Celsius".equals(u.getTypeName()))
                    .findFirst()
                    .map(TemperatureUnit::getId)
                    .orElse(units.get(0).getId());
            maxIdBefore = getMaxId(conn);
        } catch (SQLException e) {
            assumeTrue(false, "DB not available, skipping: " + e.getMessage());
        }
    }

    @AfterEach
    void cleanUp() {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "DELETE FROM temp_record WHERE id > ?")) {
            ps.setInt(1, maxIdBefore);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    void testSaveAndRetrieve() {
        TempRecordDAO dao = new TempRecordDAO();
        dao.save(100.0, 37.78, celsiusUnitId, "en");
        List<TempRecord> records = dao.getAllRecords();
        assertFalse(records.isEmpty());
        assertEquals(100.0, records.get(0).getInputValue(), 0.001);
    }

    @Test
    void testGetAllRecords_notNull() {
        List<TempRecord> records = new TempRecordDAO().getAllRecords();
        assertNotNull(records);
    }

    @Test
    void testSavedRecord_hasCorrectValues() {
        TempRecordDAO dao = new TempRecordDAO();
        dao.save(212.0, 100.0, celsiusUnitId, "en");

        TempRecord latest = dao.getAllRecords().get(0);
        assertEquals(212.0, latest.getInputValue(),  0.001);
        assertEquals(100.0, latest.getOutputValue(), 0.001);
    }

    @Test
    void testSavedRecord_storesLanguage() {
        TempRecordDAO dao = new TempRecordDAO();
        dao.save(0.0, 0.0, celsiusUnitId, "fi");

        TempRecord latest = dao.getAllRecords().get(0);
        assertEquals("fi", latest.getLanguage());
    }

    @Test
    void testGetAllRecords_maxFive() {
        TempRecordDAO dao = new TempRecordDAO();
        for (int i = 0; i < 7; i++) {
            dao.save(i, i, celsiusUnitId, "en");
        }
        List<TempRecord> records = dao.getAllRecords();
        assertTrue(records.size() <= 5, "getAllRecords must return at most 5 records");
    }

    private int getMaxId(Connection conn) throws SQLException {
        try (ResultSet rs = conn.createStatement()
                .executeQuery("SELECT COALESCE(MAX(id), 0) FROM temp_record")) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }
}
