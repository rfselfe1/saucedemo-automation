package com.saucedemo.utils;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

public final class FileReaderHelper {

    private FileReaderHelper() {
        // Prevent object creation
    }

    public static String readResource(String filePath) {

        try (InputStream input =
                     FileReaderHelper.class
                             .getClassLoader()
                             .getResourceAsStream(filePath)) {

            if (input == null) {
                throw new IllegalStateException(
                        "Resource file not found: " + filePath
                );
            }

            return new String(
                    input.readAllBytes(),
                    StandardCharsets.UTF_8
            );

        } catch (IOException e) {
            throw new UncheckedIOException(
                    "Unable to read resource file: " + filePath,
                    e
            );
        }
    }
}
