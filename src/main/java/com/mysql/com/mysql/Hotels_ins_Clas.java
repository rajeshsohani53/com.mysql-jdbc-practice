package com.mysql.com.mysql;

import java.beans.Statement;
import java.sql.Connection;
import java.sql.DriverManager;

public class Hotels_ins_Clas {

	public static void main(String[] args) {
		  String url="jdbc:mysql://localhost:3306/studentdb";
		  String user="javauser";
		  String password="password123";
		  try
		  {
			  Connection con = DriverManager.getConnection(url, user, password);
			  String sql="INSERT INTO hotels(hname,speciality,location,rating)"+
					  "VALUES('Sky Touch','Loni Dosa','CIDCI','4.2')";
					  	//"INSERT INTO hotels(hname, speciality, location, rating) "
			  Statement stmt=(Statement) con.createStatement();
			  
		  }catch(Exception e)
		  {
			  e.printStackTrace();
		  }

	}

}
