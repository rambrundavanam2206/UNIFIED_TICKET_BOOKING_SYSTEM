package dao;

import db.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Search2DAO {

    public static List<String[]> fetchByTrain(
            int trainId,
            String trainName,
            String scheduleDate) {

        List<String[]> results = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                "SELECT ts.schedule_id, t.train_name, " +
                "t.source_station, t.destination_station, " +
                "ts.journey_date, ts.departure_time, ts.arrival_time, " +
                "ts.available_seats, ts.ac_seats, ts.sl_seats, ts.gn_seats " +
                "FROM train_schedule ts " +
                "JOIN train t ON ts.train_id = t.train_id " +
                "WHERE t.train_id = ? " +
                "AND LOWER(t.train_name) LIKE LOWER(?) " +
                "AND ts.journey_date = TO_DATE(?, 'YYYY-MM-DD')";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, trainId);
            ps.setString(2, "%" + trainName + "%");
            ps.setString(3, scheduleDate);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                results.add(new String[]{
                    String.valueOf(rs.getInt("schedule_id")),
                    rs.getString("train_name"),
                    rs.getString("source_station"),
                    rs.getString("destination_station"),
                    rs.getDate("journey_date").toString(),
                    rs.getString("departure_time"),
                    rs.getString("arrival_time"),
                    String.valueOf(rs.getInt("available_seats")),
                    String.valueOf(rs.getInt("ac_seats")),
                    String.valueOf(rs.getInt("sl_seats")),
                    String.valueOf(rs.getInt("gn_seats"))
                });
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
