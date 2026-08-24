package org.example;

import java.sql.*;

public class CallFetch {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/b8_students";
        String username = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            CallableStatement cs =
                    con.prepareCall("{call get_employees()}");

            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getDouble("sal")
                );
            }

            rs.close();
            cs.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}