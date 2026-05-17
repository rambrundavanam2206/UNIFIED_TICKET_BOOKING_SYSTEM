package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import db.DBConnection;

public class Search1DAO {

    // Fetch schedules based on source, destination, and date
    public static List<String[]> search(String source, String destination, String journeyDate) {
        List<String[]> results = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection(); // your DB connection class

            String sql = "SELECT ts.schedule_id, t.train_name, t.source_station, t.destination_station, ts.journey_date, ts.departure_time, ts.arrival_time, ts.available_seats, ts.ac_seats, ts.sl_seats, ts.gn_seats " +
                         "FROM train_schedule ts " +
                         "JOIN train t ON ts.train_id = t.train_id " +
                         "WHERE t.source_station = ? AND t.destination_station = ? AND ts.journey_date = TO_DATE(?, 'YYYY-MM-DD')";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, source);
            ps.setString(2, destination);
            ps.setString(3, journeyDate);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String[] row = new String[] {
                    String.valueOf(rs.getInt("schedule_id")),
                    rs.getString("train_name"),
                    rs.getString("source_station"),
                    rs.getString("destination_station"),
                    rs.getString("journey_date"),
                    rs.getString("departure_time"),
                    rs.getString("arrival_time"),
                    String.valueOf(rs.getInt("available_seats")),
                    String.valueOf(rs.getInt("ac_seats")),
                    String.valueOf(rs.getInt("sl_seats")),
                    String.valueOf(rs.getInt("gn_seats"))
                };
                results.add(row);
            }

            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return results;
    }
}
