package com.saucedemo.utils;

import com.saucedemo.config.ConfigManager;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseHelper {

    private DatabaseHelper() {
        // Prevent object creation
    }

    public static Connection getConnection() {

        String url =
                ConfigManager.get("db.url");

        String username =
                ConfigManager.get("db.username");

        String password =
                ConfigManager.get("db.password");

        try {
            return DriverManager.getConnection(
                    url,
                    username,
                    password
            );

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Unable to connect to database",
                    e
            );
        }
    }

    public static Object executeScalar(String query) {

        try (
                Connection connection = getConnection();
                var statement = connection.createStatement();
                var resultSet = statement.executeQuery(query)
        ) {

            if (resultSet.next()) {
                return resultSet.getObject(1);
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Unable to execute SQL query",
                    e
            );
        }
    }
    
    public static Object executeScalar(
            String query,
            String value
    ) {

        try (
                Connection connection = getConnection();
                var statement =
                        connection.prepareStatement(query)
        ) {

            statement.setString(1, value);

            try (var resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {
                    return resultSet.getObject(1);
                }

                return null;
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Unable to execute parameterized SQL query",
                    e
            );
        }
    }
    
    
}