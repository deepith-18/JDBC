package org.example;

import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;

public class PropertyFile {

    public static void main(String[] args) {

        try {
            // Read properties file
            FileReader fr = new FileReader("src/main/config.properties");

            Properties p = new Properties();
            p.load(fr);

            // Get database details
            String url = p.getProperty("url");
            String username = p.getProperty("username");
            String password = p.getProperty("password");
            String driver = p.getProperty("driver");

            // Load MySQL driver
            Class.forName(driver);

            // Create connection
            Connection con = DriverManager.getConnection(
                    url,
                    username,
                    password
            );

            System.out.println("Database connected successfully!");

            // Create statement
            Statement stmt = con.createStatement();

            // Query laptop table
            String query = "SELECT * FROM laptop";

            ResultSet rs = stmt.executeQuery(query);

            // Get number of columns
            int columnCount = rs.getMetaData().getColumnCount();

            // Print column names
            for (int i = 1; i <= columnCount; i++) {
                System.out.print(rs.getMetaData().getColumnName(i) + "\t");
            }

            System.out.println();
            System.out.println("--------------------------------------");

            // Print table data
            while (rs.next()) {

                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(rs.getString(i) + "\t");
                }

                System.out.println();
            }

            // Close resources
            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}