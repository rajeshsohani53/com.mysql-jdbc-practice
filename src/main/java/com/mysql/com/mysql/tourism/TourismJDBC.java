package com.mysql.com.mysql.tourism;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TourismJDBC {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/tourist_places";
        String username = "javauser";
        String password = "password123";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            if (con != null) {
                System.out.println("connected to MySQL successfully!");
                
                // Create object
                TouristPlace place = new TouristPlace(
                    0,
                    "Taj Mahal",
                    "White Marble",
                    "Uttar Pradesh"
                );
                
                // Insert using string concatenation
                insertPlace(con, place);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void insertPlace(Connection con, TouristPlace place) {
        // String concatenation with object getters
        String query = "INSERT INTO tourism (placename, famousSpot, state) VALUES ('" 
                     + place.getPlacename() + "', '" 
                     + place.getFamousSpot() + "', '" 
                     + place.getState() + "')";
        
        try {
            Statement st = con.createStatement();
            int result = st.executeUpdate(query);
            
            if (result > 0) {
                System.out.println("✅ Inserted: " + place.getPlacename());
            }
            
            st.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}