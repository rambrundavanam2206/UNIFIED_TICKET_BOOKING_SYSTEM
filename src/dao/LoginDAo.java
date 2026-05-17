package dao;

import java.sql.*;
import db.DBConnection;

public class LoginDAO {

    public static String validateLogin(String username, String password) {

        String sql = "SELECT password, role FROM users WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String dbPassword = rs.getString("password");
                String role = rs.getString("role");

                if (!dbPassword.equals(password)) {
                    return "WRONG_PASSWORD";
                }

                return role;  // USER or ADMIN
            } else {
                return "NOT_FOUND";
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
