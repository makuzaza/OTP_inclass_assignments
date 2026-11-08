package app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TempRecordTest {

    @Test
    void testGetters() {
        TempRecord record = new TempRecord(1, 212.0, 100.0, 2, "Fahrenheit", "en", "2026-10-02 10:00:00");
        assertEquals(1, record.getId());
        assertEquals(212.0, record.getInputValue(),  0.001);
        assertEquals(100.0, record.getOutputValue(), 0.001);
        assertEquals(2, record.getUnitId());
        assertEquals("Fahrenheit", record.getUnitName());
        assertEquals("en", record.getLanguage());
        assertEquals("2026-10-02 10:00:00", record.getCreatedAt());
    }

    @Test
    void testKelvinRecord() {
        TempRecord record = new TempRecord(2, 300.0, 26.85, 3, "Kelvin", "fi", "2026-10-02 11:00:00");
        assertEquals("Kelvin", record.getUnitName());
        assertEquals(26.85, record.getOutputValue(), 0.001);
        assertEquals("fi", record.getLanguage());
    }
}
