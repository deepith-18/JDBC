package org.example;

import java.sql.*;

public class InsertData {
    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/b8_students";

            Connection con = DriverManager.getConnection(
                    url, "root", "root"
            );

            String query = "INSERT INTO Laptop VALUES (?, ?, ?)";

            PreparedStatement stmt = con.prepareStatement(query);

            // First record
            stmt.setInt(1, 101);
            stmt.setString(2, "Dell");
            stmt.setInt(3, 55000);
            stmt.addBatch();

            // Second record
            stmt.setInt(1, 102);
            stmt.setString(2, "HP");
            stmt.setInt(3, 45000);
            stmt.addBatch();

            // Third record
            stmt.setInt(1, 103);
            stmt.setString(2, "Lenovo");
            stmt.setInt(3, 60000);
            stmt.addBatch();

            // Execute all INSERT statements
            int[] result = stmt.executeBatch();

            System.out.println(result.length + " records inserted");

            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}