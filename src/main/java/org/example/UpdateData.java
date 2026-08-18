package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class UpdateData {

    public static void main(String[] args) {

        Connection con = null;
        Statement stmt = null;

        try {

            // 1. Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Database connection
            String url = "jdbc:mysql://localhost:3306/b8_students";

            con = DriverManager.getConnection(
                    url,
                    "root",
                    "root"
            );

            System.out.println("Connected to MySQL successfully!");

            // 3. Create Statement
            stmt = con.createStatement();

            // 4. SQL Query
            String query =
                    "UPDATE students SET name = 'Ramesh' WHERE student_id = 5";

            // 5. Execute UPDATE
            int result = stmt.executeUpdate(query);

            // 6. Check result
            if (result > 0) {
                System.out.println(
                        "Data Updated Successfully. Rows affected: "
                                + result
                );
            } else {
                System.out.println(
                        "No data updated. Student with id = 5 not found."
                );
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {

            // 7. Close resources
            try {

                if (stmt != null) {
                    stmt.close();
                }

                if (con != null) {
                    con.close();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}