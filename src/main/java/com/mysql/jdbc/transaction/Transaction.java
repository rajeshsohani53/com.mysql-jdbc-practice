package com.mysql.jdbc.transaction;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Transaction {

    public static void main(String[] args) {

        Connection con = null;

        try {

            con = ConnectionProvider.getConnection();

            String sql =
                "INSERT INTO laptop(lname, price, storage) VALUES (?, ?, ?)";

            PreparedStatement stmt = con.prepareStatement(sql);

            con.setAutoCommit(false);

            stmt.setString(1, "Acer Aspire 7");
            stmt.setInt(2, 62000);
            stmt.setString(3, "512GB");
            stmt.addBatch();

            stmt.setString(1, "ASUS TUF Gaming");
            stmt.setInt(2, 75000);
            stmt.setString(3, "256GB");
            stmt.addBatch();

            stmt.setString(1, "Apple MacBook Air M2");
            stmt.setInt(2, 95000);
            stmt.setString(3, "256GB");
            stmt.addBatch();

            int[] result = stmt.executeBatch();

            con.commit();

            System.out.println(
                "Inserted Records: " + result.length);

        } catch (Exception e) {

            try {
                if (con != null) {
                    con.rollback();
                    System.out.println("Transaction Rolled Back");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }
    }
}