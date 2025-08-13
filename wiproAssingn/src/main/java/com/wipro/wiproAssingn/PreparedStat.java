package com.wipro.wiproAssingn;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PreparedStat {
    public static void main(String[] args) {
        String jdbcUrl = "jdbc:mysql://localhost:3306/wiprodb";
        String username = "root";
        String password = "9309562444";
        String userId = "50"; // example user input

        String query = "SELECT * FROM employee WHERE eno = ?";

        try (Connection conn = DriverManager.getConnection(jdbcUrl, username, password);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, Integer.parseInt(userId)); // Set the first parameter in the query to the userId

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                System.out.println("User ID: " + rs.getInt("eno"));
                System.out.println("Username: " + rs.getString("ename"));
                // Other columns...
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}