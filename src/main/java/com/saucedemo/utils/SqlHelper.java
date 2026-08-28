package com.saucedemo.utils;

public final class SqlHelper {

    private SqlHelper() {
        // Prevent object creation
    }

    public static String countUserByEmail() {

        return "SELECT COUNT(*) "
                + "FROM users "
                + "WHERE email = ?";
    }
}
