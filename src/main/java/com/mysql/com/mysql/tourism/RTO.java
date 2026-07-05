package com.mysql.com.mysql.tourism;
import com.databaseconnection.*;
import java.sql.*;
import java.util.Scanner;
public class RTO {

	public static void main(String[] args) {
		ConnectionProvider c=new ConnectionProvider();
		Connection con=c.getConnection();
		
		Scanner sc=new Scanner(System.in);
		while(true)
		{
			System.out.println("press 1 continue otherwise 2");
			int ch=sc.nextInt();
			sc.nextLine();
			switch(ch)
			{
			case 1:
			{
				RTO_DOW v1=new RTO_DOW();
				System.out.println("Enter the Vehicle name");
			    String vname=sc.nextLine();
			    
			    System.out.println("Enter the Vehicle Number");
			    String vnumber=sc.nextLine();
			    
			    System.out.println("Enter the Vehicle Tyep");
			    String vtype=sc.nextLine();
			    
			    v1.setVehicleName(vname);
			    v1.setVehicleNumber(vnumber);
			    v1.setVehicleType(vtype);
				
				String sql="insert into rtc(vehicleName,vehicleNumber,vehicleType) Values('"+v1.getVehicleName()+"','"+v1.getVehicleNumber()+"','"+v1.getVehicleType()+"')";
				
				//String query="insert into mycar(carID,carName,Price)Values('"+car1.getCarId()+"','"+car1.getCarName()+"','"+car1.getPrice()+"')";
		        
				
				try {
					PreparedStatement ps=con.prepareStatement(sql);
					
					int i=ps.executeUpdate();
					System.out.println("Data entered sucessfully..........."+i);
					
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;
			}case 2:
			{
				System.out.println("Thanku ");
				return;
			}
			 default:
			{
				System.out.println("Enter the valid choice");
			}
			}
		}
	}

}
