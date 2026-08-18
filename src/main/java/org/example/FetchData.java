package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class FetchData {

    public static void main(String[] args) {

        Connection con = null;
        Statement stmt = null;

        try {

            // 1. Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Database URL
            String url = "jdbc:mysql://localhost:3306/b8_students";

            // 3. Establish connection
            con = DriverManager.getConnection(
                    url,
                    "root",
                    "root"
            );

            System.out.println("Database connected successfully\n");

            // 4. Create Statement
            stmt = con.createStatement();

            // 5. SQL query
            String query = "SELECT * FROM students";

            // 6. Execute SELECT query
            ResultSet rs = stmt.executeQuery(query);

            // 7. Display table heading
            System.out.println("-------------------------------------");
            System.out.printf(
                    "%-12s %-15s %-15s%n",
                    "Student ID",
                    "Name",
                    "City"
            );
            System.out.println("-------------------------------------");

            // 8. Read ResultSet
            while (rs.next()) {

                int id = rs.getInt("student_id");
                String name = rs.getString("name");
                String city = rs.getString("city");

                System.out.printf(
                        "%-12d %-15s %-15s%n",
                        id,
                        name,
                        city
                );
            }

            System.out.println("-------------------------------------");

            // 9. Close resources
            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}