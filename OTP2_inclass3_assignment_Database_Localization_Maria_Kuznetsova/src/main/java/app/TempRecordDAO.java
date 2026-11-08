package app;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TempRecordDAO {

    public void save(double inputValue, double outputValue, int unitId, String language) {
        String sql = "INSERT INTO temp_record (input_value, output_value, unit_id, language) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, inputValue);
            ps.setDouble(2, outputValue);
            ps.setInt(3, unitId);
            ps.setString(4, language);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<TempRecord> getAllRecords() {
        List<TempRecord> list = new ArrayList<>();
        String sql = "SELECT tr.id, tr.input_value, tr.output_value, tr.unit_id, " +
                     "tu.type_name, tr.language, tr.created_at " +
                     "FROM temp_record tr " +
                     "JOIN temperature_unit tu ON tr.unit_id = tu.id " +
                     "ORDER BY tr.created_at DESC, tr.id DESC " +
                     "LIMIT 5";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new TempRecord(
                    rs.getInt("id"),
                    rs.getDouble("input_value"),
                    rs.getDouble("output_value"),
                    rs.getInt("unit_id"),
                    rs.getString("type_name"),
                    rs.getString("language"),
                    rs.getString("created_at")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
