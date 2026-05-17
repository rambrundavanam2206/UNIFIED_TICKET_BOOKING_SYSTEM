package dao;

import java.sql.*;
import db.DBConnection;

public class SignupDAO {

    public static boolean registerUser(String username, String password) {

        String checkSql = "SELECT username FROM users WHERE username = ?";
        String insertSql = "INSERT INTO users (username, password, role) VALUES (?, ?, 'USER')";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setString(1, username);
            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                return false; // already exists
            }

            PreparedStatement insertPs = con.prepareStatement(insertSql);
            insertPs.setString(1, username);
            insertPs.setString(2, password);

            insertPs.executeUpdate();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
