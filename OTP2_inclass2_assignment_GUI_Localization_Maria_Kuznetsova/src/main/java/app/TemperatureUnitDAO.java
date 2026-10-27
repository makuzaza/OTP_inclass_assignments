package app;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TemperatureUnitDAO {

    public List<TemperatureUnit> getAllUnits() {
        List<TemperatureUnit> list = new ArrayList<>();
        String sql = "SELECT id, type_name FROM temperature_unit";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new TemperatureUnit(rs.getInt("id"), rs.getString("type_name")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
