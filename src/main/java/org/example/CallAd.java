package org.example;

import java.sql.*;

public class CallAd {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/b8_students";
        String username = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            CallableStatement cs =
                    con.prepareCall("{call add_employee(?, ?, ?)}");

            cs.setInt(1, 102);
            cs.setString(2, "Adani");
            cs.setDouble(3, 99999999);

            cs.execute();

            System.out.println("Employee added successfully");

            cs.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}