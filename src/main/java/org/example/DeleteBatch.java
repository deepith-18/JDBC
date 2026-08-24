package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Properties;
public class DeleteBatch {
    public static void main(String[] args){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/b8_students";

            Connection con = DriverManager.getConnection(
                    url, "root", "root"
            );

            String query = "DELETE FROM Laptop WHERE id = ?";

            PreparedStatement stmt = con.prepareStatement(query);

            // Delete laptop with id 101
            stmt.setInt(1, 101);
            stmt.addBatch();


            // Delete laptop with id 102
            stmt.setInt(1, 102);
            stmt.addBatch();

            // Delete laptop with id 103
            stmt.setInt(1, 103);
            stmt.addBatch();

            int[] result = stmt.executeBatch();

            System.out.println("Batch delete completed");

            for (int i = 0; i < result.length; i++) {
                System.out.println(
                        "Delete " + (i + 1) +
                                ": " + result[i] + " row affected"
                );
            }

            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}