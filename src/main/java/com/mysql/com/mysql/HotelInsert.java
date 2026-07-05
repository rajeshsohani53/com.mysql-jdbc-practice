package com.mysql.com.mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class HotelInsert {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "javauser";
        String password = "password123";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            Statement st = con.createStatement();

            String sql = "INSERT INTO hotels(hname, speciality, location, rating) "
                    + "VALUES('Vaishali', 'South Indian', 'FC Road', 3)";

            int rows = st.executeUpdate(sql);

            System.out.println(rows + " Record Inserted Successfully!");

            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
