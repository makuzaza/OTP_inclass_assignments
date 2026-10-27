package app;

import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.SQLException;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class DBConnectionTest {

    @Test
    void testConnectionIsNotNull() {
        try (Connection conn = DBConnection.getConnection()) {
            assertNotNull(conn);
            assertFalse(conn.isClosed());
        } catch (SQLException e) {
            assumeTrue(false, "DB not available, skipping: " + e.getMessage());
        }
    }

    @Test
    void testConnectionIsValid() {
        try (Connection conn = DBConnection.getConnection()) {
            assertTrue(conn.isValid(2));
        } catch (SQLException e) {
            assumeTrue(false, "DB not available, skipping: " + e.getMessage());
        }
    }
}
