package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class App {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/b8_students";
        String username = "root";
        String password = "root";

        String query = "SELECT * FROM students";

        try {
            // 1. Establish connection
            Connection con = DriverManager.getConnection(
                    url,
                    username,
                    password
            );

            System.out.println("Connected to MySQL successfully!\n");

            // 2. Create statement
            Statement stmt = con.createStatement();

            // 3. Execute query
            ResultSet rs = stmt.executeQuery(query);

            // 4. Display data
            System.out.println("-------------------------------------");
            System.out.printf("%-12s %-15s %-15s%n",
                    "Student ID", "Name", "City");
            System.out.println("-------------------------------------");

            while (rs.next()) {

                int id = rs.getInt("student_id");
                String name = rs.getString("name");
                String city = rs.getString("city");

                System.out.printf("%-12d %-15s %-15s%n",
                        id, name, city);
            }

            System.out.println("-------------------------------------");

            // 5. Close connection
            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}