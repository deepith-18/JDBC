package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DeleteData {

    public static void main(String[] args) {

        Connection con = null;
        Statement stmt = null;

        try{

            // Load the JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            //Database URL
            String url = "jdbc:mysql://localhost:3306/b8_students";

            //Establish the Connection
            con = DriverManager.getConnection(url,"root","root");

            System.out.println("Connected to database successfully");

            //Create the Statement
            stmt = con.createStatement();

            String query = "DELETE FROM students WHERE student_id = 5";
            int result = stmt.executeUpdate(query);

            //Check the result
            if(result == 1){
                System.out.println("Student deleted successfully");
            }else{
                System.out.println("Student not deleted successfully");
            }


        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
