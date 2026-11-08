package app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String HOST = System.getProperty("db.host", "localhost");
    private static final String URL = "jdbc:mariadb://" + HOST + ":3306/temp_converter_db";
    private static final String USER = "temp_user";
    private static final String PASSWORD = "temp_password";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
