package com.saucedemo.driver;

import com.saucedemo.config.ConfigManager;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public final class DriverFactory {

    private DriverFactory() {
        // Prevent object creation
    }

    public static WebDriver create() {

        String browser = ConfigManager.get("browser").toLowerCase();
        boolean headless = ConfigManager.bool("headless");

        WebDriver driver = switch (browser) {

            case "firefox" ->
                    new FirefoxDriver(firefoxOptions(headless));

            case "edge" ->
                    new EdgeDriver(edgeOptions(headless));

            default ->
                    new ChromeDriver(chromeOptions(headless));
        };

        driver.manage()
                .timeouts()
                .implicitlyWait(Duration.ZERO);

        driver.manage()
                .timeouts()
                .pageLoadTimeout(
                        Duration.ofSeconds(
                                ConfigManager.integer("pageLoadTimeoutSeconds")
                        )
                );

        if (!headless) {
            driver.manage().window().maximize();
        }

        return driver;
    }

    private static ChromeOptions chromeOptions(boolean headless) {

        ChromeOptions options = new ChromeOptions();

        if (headless) {
            options.addArguments("--headless=new");
        }

        options.addArguments(
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--window-size=1920,1080"
        );

        return options;
    }

    private static EdgeOptions edgeOptions(boolean headless) {

        EdgeOptions options = new EdgeOptions();

        if (headless) {
            options.addArguments("--headless=new");
        }

        options.addArguments(
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--window-size=1920,1080"
        );

        return options;
    }

    private static FirefoxOptions firefoxOptions(boolean headless) {

        FirefoxOptions options = new FirefoxOptions();

        if (headless) {
            options.addArguments("-headless");
        }

        return options;
    }
}