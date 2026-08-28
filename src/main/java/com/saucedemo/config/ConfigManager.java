package com.saucedemo.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigManager {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input =
                     ConfigManager.class
                             .getClassLoader()
                             .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new IllegalStateException("config.properties missing");
            }

            PROPERTIES.load(input);

        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private ConfigManager() {
        // Prevent object creation
    }

    public static String get(String key) {

        String envKey = "SAUCE_" + key
                .replaceAll("([a-z])([A-Z])", "$1_$2")
                .replaceAll("[^A-Za-z0-9]", "_")
                .toUpperCase();

        String envValue = System.getenv(envKey);

        return System.getProperty(
                key,
                envValue != null
                        ? envValue
                        : PROPERTIES.getProperty(key)
        );
    }

    public static boolean bool(String key) {
        return Boolean.parseBoolean(get(key));
    }

    public static int integer(String key) {
        return Integer.parseInt(get(key));
    }
}