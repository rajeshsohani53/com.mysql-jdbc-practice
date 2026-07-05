package com.mysql.batchProcessing;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class Setdata {

    public static void insert() {

        Connection con = null;

        try {

            con = ConnectionProvider.getConnection();
            con.setAutoCommit(false);
            Statement stmt = con.createStatement();
            stmt.addBatch("INSERT INTO fort(fname, distric, fort_type, acquired_year) VALUES ('Raigad Fort', 'Raigad', 'Hill Fort', '1674')");
            stmt.addBatch("INSERT INTO fort(fname, distric, fort_type, acquired_year) VALUES ('Sindhudurg Fort', 'Sindhudurg', 'Sea Fort', '1664')");
            stmt.addBatch("INSERT INTO fort(fname, distric, fort_type, acquired_year) VALUES ('Pratapgad Fort', 'Satara', 'Hill Fort', '1656')");
            stmt.addBatch("INSERT INTO fort(fname, distric, fort_type, acquired_year) VALUES ('Red Fort', 'Delhi', 'Land Fort', '1648')");
            stmt.addBatch("INSERT INTO fort(fname, distric, fort_type, acquired_year) VALUES ('Golconda Fort', 'Hyderabad', 'Hill Fort', '1518')");
            int[] a = stmt.executeBatch();
            con.commit();
            System.out.println(a.length + " Data Inserted Successfully...");
            System.out.println("Thank You...");
        } catch (Exception e) {

            try 
            {
                if (con != null) 
                {
                    con.rollback();
                }
            }catch (Exception ex)
                {
                ex.printStackTrace();
                }

            e.printStackTrace();
        }
    }
    
    
    
    public static void insert02() {

        Connection con = null;

        try {

            con = ConnectionProvider.getConnection();
            con.setAutoCommit(false);
            String sql="INSERT INTO fort(fname, distric, fort_type, acquired_year) VALUES(?, ?, ?, ?)";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, "Raigad Fort");
            stmt.setString(2, "Raigad");
            stmt.setString(3, "Hill Fort");
            stmt.setString(4, "2021");
            stmt.addBatch();
            
            stmt.setString(1, "A Fort");
            stmt.setString(2, "A Raigad");
            stmt.setString(3, "A Hill Fort");
            stmt.setString(4, "2022");
            stmt.addBatch();
            
            stmt.setString(1, "B Raigad Fort");
            stmt.setString(2, "B Raigad");
            stmt.setString(3, "B Hill Fort");
            stmt.setString(4, "2023");
            stmt.addBatch();
            
            int[] a = stmt.executeBatch();
            con.commit();
            System.out.println(a.length + " Data Inserted Successfully...");
            System.out.println("Thank You...");
        } catch (Exception e) {

            try 
            {
            	if(con==null)
            	{
            		con.rollback();
            	}
            	else if (con != null) 
                {
                    con.rollback();
                }
            }catch (Exception ex)
                {
                ex.printStackTrace();
                }
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        insert02();
    }
}