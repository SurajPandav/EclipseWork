package com.wipro.wiproAssingn;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class SelectQuery {
    public static void main(String[] args) {
        String jdbcUrl = "jdbc:mysql://localhost:3306/wiprodb";
        String username = "root";
        String password = "9309562444";
        String userId = "50"; // example user input

        try (Connection conn = DriverManager.getConnection(jdbcUrl, username, password);
             Statement stmt = conn.createStatement()) {

            String query = "SELECT * FROM employee WHERE eno = " + userId;
            ResultSet rs = stmt.executeQuery(query);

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