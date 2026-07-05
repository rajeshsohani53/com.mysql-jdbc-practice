package com.preparestatement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
	  ConnectionProvider c=new ConnectionProvider();
	  Connection con=c.getConnection();
	  if(con!=null)
	  {
		  System.out.println("Connected");
	  }
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter the data ");
	  System.out.println("dish name");
	  String dishname=sc.nextLine();
	  System.out.println("Enter the dish price");
	  Integer price=sc.nextInt();
	  sc.nextLine();
	  System.out.println("Enter the dish desriptiion ");
	  String description=sc.nextLine();
	  
	  //String sql="insert into menu(dish,price,description) Values(?,?,?)";
	  try {
		PreparedStatement ps=con.prepareStatement("insert into menu(dish,price,description) Values(?,?,?)");
		ps.setString(1,dishname);
		ps.setInt(2,price);
		ps.setString(3,description);
		int i=ps.executeUpdate();
		System.out.println(i);
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
			  
  
  }
}
