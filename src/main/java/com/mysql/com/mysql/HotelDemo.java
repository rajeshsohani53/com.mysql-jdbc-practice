package com.mysql.com.mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class HotelDemo {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "javauser";
        String password = "password123";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            Statement st = con.createStatement();

            String sql = """
                    CREATE TABLE IF NOT EXISTS hotels(
                        id INT PRIMARY KEY AUTO_INCREMENT,
                        hname VARCHAR(50),
                        speciality VARCHAR(50),
                        location VARCHAR(50),
                        rating INT
                    )
                    """;

            st.executeUpdate(sql);

            System.out.println("Table Created Successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}