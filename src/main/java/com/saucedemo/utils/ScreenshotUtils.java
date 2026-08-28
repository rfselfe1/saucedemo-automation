package com.saucedemo.utils;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public final class ScreenshotUtils {

    private ScreenshotUtils() {
        // Prevent object creation
    }

    public static Path capture(
            WebDriver driver,
            String directory,
            String testName
    ) {

        try {
            Files.createDirectories(
                    Path.of(directory)
            );

            String safeName = testName.replaceAll(
                    "[^a-zA-Z0-9._-]",
                    "_"
            );

            Path screenshotPath = Path.of(
                    directory,
                    safeName
                            + "_"
                            + System.currentTimeMillis()
                            + ".png"
            ).toAbsolutePath();

            Path source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE)
                    .toPath();

            Files.copy(
                    source,
                    screenshotPath,
                    StandardCopyOption.REPLACE_EXISTING
            );

            return screenshotPath;

        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}