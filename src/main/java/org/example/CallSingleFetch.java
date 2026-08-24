package org.example;

import java.sql.*;

public class CallSingleFetch {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/b8_students";
        String username = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            CallableStatement cs =
                    con.prepareCall("{call get_employee_by_id(?)}");

            cs.setInt(1, 102);

            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Salary: " + rs.getDouble("sal"));
            }

            rs.close();
            cs.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}