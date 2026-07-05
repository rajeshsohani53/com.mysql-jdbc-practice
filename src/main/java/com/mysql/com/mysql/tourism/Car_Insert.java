package com.mysql.com.mysql.tourism;


import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

//import jdk.internal.org.jline.terminal.TerminalBuilder.SystemOutput;

import java.sql.*;

public class Car_Insert {

	public static void main(String[] args) {
	       // String url = "jdbc:mysql://localhost:3306/studentdb";
	        String url = "jdbc:mysql://localhost:3306/car";  // ✅ CORRECT
	        String username = "javauser";
	        String password = "password123";

	        try {
	            Connection con = DriverManager.getConnection(url, username, password);
	            // create object 
	            Scanner sc=new Scanner(System.in);
	            
	            System.out.println("Enter the car Name");
	            String carName =sc.nextLine();
	            System.out.println("Enter the car Price");
	            String price=sc.nextLine();
	            System.out.println("Enter the car id");
	            int id =sc.nextInt();
	            
	            CarDao car1=new CarDao(id,carName,price);
	            String query="insert into mycar(carID,carName,Price)Values('"+car1.getCarId()+"','"+car1.getCarName()+"','"+car1.getPrice()+"')";
	            		      
	            Statement st = con.createStatement();
	            int result = st.executeUpdate(query);
	             

	            con.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

}
