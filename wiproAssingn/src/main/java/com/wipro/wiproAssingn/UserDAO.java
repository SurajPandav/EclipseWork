package com.wipro.wiproAssingn;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {
    private final String url = "jdbc:mysql://localhost:3306/userdb";
    private final String user = "root";
    private final String password = "9309562444"; // replace with your MySQL root password

    public Connection connect() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public void addUser(String userID, String password) {
        String hashedPassword = PasswordUtil.hashPassword(password);
        String sql = "INSERT INTO User(UserID, PasswordHash) VALUES(?, ?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, userID);
            pstmt.setString(2, hashedPassword);
            pstmt.executeUpdate();
            System.out.println("User added.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public boolean checkUser(String userID, String password) {
        String sql = "SELECT PasswordHash FROM User WHERE UserID = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, userID);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String storedHash = rs.getString("PasswordHash");
                return PasswordUtil.verifyPassword(storedHash, password);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    public static void main(String[] args) {
        UserDAO userDAO = new UserDAO();

        // Add a new user
        userDAO.addUser("exampleUser", "securePassword123");

        // Check if the user credentials are correct
        if (userDAO.checkUser("exampleUser", "securePassword123")) {
            System.out.println("Access granted");
        } else {
            System.out.println("Access denied");
        }
    }
}
