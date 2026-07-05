package com.mysql.series;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;

public class GetDataByProcedures {

    public static void pro01() {

        try {

            Connection con = ConnectionProvider.getConnection();

            CallableStatement stmt =
                    con.prepareCall("{call getAllWebSeries()}");

            ResultSet rs = stmt.executeQuery();

            while(rs.next()) {

                System.out.println(
                        rs.getInt("id") + " " +
                        rs.getString("LeadActor") + " " +
                        rs.getString("LeadActress") + " " +
                        rs.getDouble("Ratings") + " " +
                        rs.getString("SeriesName")
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}