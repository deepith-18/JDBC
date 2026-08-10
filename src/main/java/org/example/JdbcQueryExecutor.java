package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public final class JdbcQueryExecutor {

    private JdbcQueryExecutor() {
    }

    public static void main(String[] args) {
        if (args.length != 4) {
            System.out.println("Usage: java org.example.JdbcQueryExecutor <jdbc-url> <username> <password> <sql-query>");
            return;
        }

        String url = args[0];
        String username = args[1];
        String password = args[2];
        String sql = args[3];

        try {
            executeAndPrint(url, username, password, sql);
        } catch (SQLException exception) {
            System.err.println("Query execution failed: " + exception.getMessage());
        }
    }

    static void executeAndPrint(String url, String username, String password, String sql) throws SQLException {
        try (Connection connection = DriverManager.getConnection(url, username, password);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            ResultSetMetaData metaData = resultSet.getMetaData();
            int columnCount = metaData.getColumnCount();

            while (resultSet.next()) {
                StringBuilder row = new StringBuilder();
                for (int i = 1; i <= columnCount; i++) {
                    if (i > 1) {
                        row.append(" | ");
                    }
                    row.append(metaData.getColumnLabel(i)).append(": ").append(resultSet.getObject(i));
                }
                System.out.println(row);
            }
        }
    }
}
