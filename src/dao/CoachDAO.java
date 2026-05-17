package dao;

import db.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CoachDAO {

    public static List<String[]> getCoachesBySchedule(int scheduleId) {

        List<String[]> list = new ArrayList<>();

        String sql = "SELECT coach_id, coach_type, total_seats " +
                     "FROM coach WHERE schedule_id = ? ORDER BY coach_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, scheduleId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new String[]{
                    rs.getString("coach_id"),
                    rs.getString("coach_type"),
                    rs.getString("total_seats")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
