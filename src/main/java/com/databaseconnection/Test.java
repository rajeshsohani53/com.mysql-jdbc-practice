package com.databaseconnection;
import java.sql.*;
public class Test {

	public static void main(String[] args) {
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/car";
			String username="javauser";
			String password="password123";
			Connection conn=DriverManager.getConnection(url,username,password);
			if(conn!=null)
			{
				System.out.println("Connected SUcessfully ................");
			}else
			{
				System.out.println("Not Connected");
			}
		}catch(Exception e)
		{
			e.printStackTrace();
		}

	}

}
