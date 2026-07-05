package com.mysql.com.mysql;
import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {
    public static void main(String[] args) {
       // String url = "jdbc:mysql://localhost:3306/studentdb";
        String url = "jdbc:mysql://localhost:3306/tourist_places";  // ✅ CORRECT
        String username = "javauser";
        String password = "password123";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            if (con != null) {
                System.out.println("✅ Connected to MySQL successfully!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}