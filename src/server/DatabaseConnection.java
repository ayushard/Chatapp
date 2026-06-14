package server;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static Connection conn;

    public static Connection getConnection() throws SQLException {
        if (conn == null || conn.isClosed()) {
            
            String url  = "jdbc:mysql://localhost:3306/chatapp?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String pass = "admin"; // <-- change this
            conn = DriverManager.getConnection(url, user, pass);
        }
        return conn;
    }
}
