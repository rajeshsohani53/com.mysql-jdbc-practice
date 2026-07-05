package com.mysql.callablestatement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;

public class Test {

	public static void getSeriesCount()
	{
		try
		{
			Connection con=ConnectionProvider.getConnection();
			 CallableStatement stmt =
	                    con.prepareCall("{call getWebSeriesCount()}");
			 ResultSet rs = stmt.executeQuery();

	            if (rs.next()) {
	                System.out.println("Total Web Series: " + rs.getInt("TotalWebSeries"));
	            }

	            rs.close();
	            stmt.close();
	            con.close();
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void getCountByRating()
	{
		try {
            Connection con = ConnectionProvider.getConnection();

            CallableStatement stmt =
                con.prepareCall("{call getSeriesCountByRating(?)}");

            stmt.setDouble(1, 4.8);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println("Count = " + rs.getInt("TotalSeries"));
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
		
	}
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test.getSeriesCount();
		Test.getCountByRating();

	}

}
