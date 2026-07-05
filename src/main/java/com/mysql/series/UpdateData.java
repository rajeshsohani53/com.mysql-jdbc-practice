package com.mysql.series;

import java.sql.Connection;
import java.sql.PreparedStatement;

class UpdateData {

    Connection con = ConnectionProvider.getConnection();

    public void updateRating(double rating, Integer id)
    {
        try {
            String sql = "UPDATE webseries SET Ratings=? WHERE id=?";

            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setDouble(1, rating);
            stmt.setInt(2, id);

            int i = stmt.executeUpdate();

            System.out.println("Rows Updated: " + i);

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}