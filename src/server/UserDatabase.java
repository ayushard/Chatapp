package server;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDatabase {

    public static boolean authenticate(String username, String password) {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            boolean ok = rs.next();
            rs.close();
            ps.close();
            System.out.println("Login attempt for " + username + " -> " + ok);
            return ok;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public static boolean usernameExists(String username) {
    try {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT id FROM users WHERE username = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, username);
        ResultSet rs = ps.executeQuery();
        boolean exists = rs.next();
        rs.close();
        ps.close();
        return exists;
    } catch (Exception e) {
        e.printStackTrace();
        return true;
    }
}

public static boolean registerUser(String username, String password) {
    try {
        if (usernameExists(username)) return false;
        Connection conn = DatabaseConnection.getConnection();
        String sql = "INSERT INTO users(username, password) VALUES (?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, username);
        ps.setString(2, password);
        ps.executeUpdate();
        ps.close();
        return true;
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

}
