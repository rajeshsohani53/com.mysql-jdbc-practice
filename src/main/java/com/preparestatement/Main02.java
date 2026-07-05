package com.preparestatement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;


public class Main02 {
	
	public void getData()
	{
		ConnectionProvider02 cp = new ConnectionProvider02();
		try
		{
			//execute query return typre--> return set
			Connection con3=cp.getConnection();
			Statement st=con3.createStatement();
			ResultSet rs=st.executeQuery("select * from myipl");
			while(rs.next())
			{
				System.out.print(rs.getInt(1) +" " );
				System.out.print(rs.getString(2)+" " );
				System.out.print(rs.getInt(3)+" " );
				System.out.print(rs.getString(4)+" " );
				System.out.print(rs.getString(5)+" " );
				System.out.println();
			}
			
		}catch(Exception e)
		{
			
		}
	}

    public static void main(String[] args) {

        ConnectionProvider02 cp = new ConnectionProvider02();

        try {

            Connection con = cp.getConnection();

            String tname = "BlackBox";
             Integer noOfTrophies = 20;
            String captain = "Hugging_Face";
             String bestPlayer = "Quen 3.5";

            PreparedStatement stmt = con.prepareStatement("insert into myipl(tname,noOfTrophies,captain,bestPlayer) values(?,?,?,?)");

            stmt.setString(1, tname);
            stmt.setInt(2, noOfTrophies);
            stmt.setString(3, captain);
            stmt.setString(4, bestPlayer);

            int rows = stmt.executeUpdate();

            System.out.println(rows + " Data inserted successfully Thankyou ");

            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}