// package db;

// import java.sql.Connection;
// import java.sql.DriverManager;

// public class DBConnection {

//     public static Connection getConnection() {
//         try {
//             Class.forName("oracle.jdbc.OracleDriver");

//             return DriverManager.getConnection(
//                 "jdbc:oracle:thin:@//localhost:1521/FREEPDB1",
//                 "ticket_admin",
//                 "ticket"
//             );

//         } catch (Exception e) {
//             System.out.println("DB Connection Failed");
//             e.printStackTrace();
//             return null;
//         }
//     }
// }
package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Manually connect to Oracle DB
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Load Oracle JDBC Driver
            Class.forName("oracle.jdbc.OracleDriver");

            // Connect to DB (replace username/password if needed)
            conn = DriverManager.getConnection(
                "jdbc:oracle:thin:@//localhost:1521/FREEPDB1", 
                "ticket_admin", 
                "ticket"
            );

            System.out.println("DB Connection Successful!");
        } catch (ClassNotFoundException e) {
            System.out.println("Oracle JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Failed to connect to DB!");
            e.printStackTrace();
        }
        return conn;
    }
}
