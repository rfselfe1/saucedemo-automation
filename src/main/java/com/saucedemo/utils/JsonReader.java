package com.saucedemo.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;

public final class JsonReader {

    private static final ObjectMapper MAPPER =
            new ObjectMapper();

    private JsonReader() {
        // Prevent object creation
    }

    public static String getValue(
            String fileName,
            String section,
            String key
    ) {

        String resourcePath =
                "testdata/" + fileName;

        try (InputStream input =
                     JsonReader.class
                             .getClassLoader()
                             .getResourceAsStream(resourcePath)) {

            if (input == null) {
                throw new IllegalStateException(
                        "JSON test data file not found: "
                                + resourcePath
                );
            }

            JsonNode root =
                    MAPPER.readTree(input);

            JsonNode sectionNode =
                    root.get(section);

            if (sectionNode == null) {
                throw new IllegalArgumentException(
                        "JSON section not found: "
                                + section
                );
            }

            JsonNode valueNode =
                    sectionNode.get(key);

            if (valueNode == null) {
                throw new IllegalArgumentException(
                        "JSON key not found: "
                                + key
                );
            }

            return valueNode.asText();

        } catch (IOException e) {
            throw new RuntimeException(
                    "Unable to read JSON test data",
                    e
            );
        }
    }
}