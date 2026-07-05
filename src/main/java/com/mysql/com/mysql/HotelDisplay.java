package com.mysql.com.mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class HotelDisplay {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "javauser";
        String password = "password123";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            Statement st = con.createStatement();
            

            ResultSet rs = st.executeQuery("SELECT * FROM hotels");

            System.out.println("ID\tName\t\tSpeciality\t\tLocation\tRating");

            while (rs.next()) {

                int id = rs.getInt("id");
                String hname = rs.getString("hname");
                String speciality = rs.getString("speciality");
                String location = rs.getString("location");
                int rating = rs.getInt("rating");

                System.out.println(
                        id + "\t" +
                        hname + "\t\t" +
                        speciality + "\t\t" +
                        location + "\t" +
                        rating);
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}