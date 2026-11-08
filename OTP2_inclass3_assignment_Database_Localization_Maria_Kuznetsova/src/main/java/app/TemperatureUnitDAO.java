package app;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TemperatureUnitDAO {

    public List<TemperatureUnit> getAllUnits() {
        return getAllUnits("en");
    }

    public List<TemperatureUnit> getAllUnits(String lang) {
        List<TemperatureUnit> list = new ArrayList<>();
        String sql = """
                SELECT tu.id,
                       tu.type_name,
                       COALESCE(t.name, fb.name, tu.type_name) AS localized_name,
                       COALESCE(t.description, fb.description, '')  AS description
                FROM temperature_unit tu
                LEFT JOIN unit_translation t  ON tu.id = t.unit_id AND t.lang  = ?
                LEFT JOIN unit_translation fb ON tu.id = fb.unit_id AND fb.lang = 'en'
                """;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, lang);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new TemperatureUnit(
                    rs.getInt("id"),
                    rs.getString("type_name"),
                    rs.getString("localized_name"),
                    rs.getString("description")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
