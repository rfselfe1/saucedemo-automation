package com.saucedemo.tests.database;

import com.saucedemo.utils.DatabaseHelper;

import java.sql.Connection;
import java.sql.SQLException;

import org.testng.Assert;
import org.testng.annotations.Test;

public final class DatabaseConnectionTest {

    @Test
    public void canConnectToDatabase() {

        try (Connection connection =
                     DatabaseHelper.getConnection()) {

            Assert.assertNotNull(
                    connection,
                    "Database connection should not be null"
            );

            Assert.assertFalse(
                    connection.isClosed(),
                    "Database connection should be open"
            );

            System.out.println(
                    "Database connection successful"
            );

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Database connection test failed",
                    e
            );
        }
    }
}