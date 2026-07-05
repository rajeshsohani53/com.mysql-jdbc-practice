package com.jdbc.cartoon;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class GetData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConnectionProvider c=new ConnectionProvider();
		try
		{
			Connection con=c.getConnection();
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery("select * from cartoon where channel='hungama'");
			while(rs.next())
			{
				System.out.print(rs.getString(2));
				
			}
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}

	}

}
