package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateBatch {
    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/b8_students";

            Connection con = DriverManager.getConnection(
                    url, "root", "root"
            );

            String query = "UPDATE Laptop SET price =  ?, name = ? WHERE id = ?";

            PreparedStatement stmt = con.prepareStatement(query);

            // Update laptop 101
            stmt.setInt(1, 60000);
            stmt.setString(2, "Dell Updated");
            stmt.setInt(3, 101);
            stmt.addBatch();

            // Update laptop 102
            stmt.setInt(1, 50000);
            stmt.setString(2, "HP Updated");
            stmt.setInt(3, 102);
            stmt.addBatch();

            // Update laptop 103
            stmt.setInt(1, 65000);
            stmt.setString(2, "Lenovo Updated");
            stmt.setInt(3, 103);
            stmt.addBatch();

            // Execute all updates
            int[] result = stmt.executeBatch();

            System.out.println("Batch update completed");

            for (int i = 0; i < result.length; i++) {
                System.out.println(
                        "Update " + (i + 1) +": " + result[i] + " row affected"
                );
            }

            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}