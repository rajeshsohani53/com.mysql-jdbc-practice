package com.databaseconnection;
import java.sql.Connection;
public class Test02 {

	public static void main(String[] args) {
			ConnectionProvider c=new ConnectionProvider();
			Connection conn=c.getConnection();
			if(conn!=null)
			{
				System.out.println("Connected Sucessfully ");
			}else
			{
				System.out.println("Not Connected");
			}

	}

}
