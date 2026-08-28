package com.saucedemo.tests;

import com.saucedemo.driver.DriverFactory;
import com.saucedemo.driver.DriverManager;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {

    private static final Logger LOGGER =
            LogManager.getLogger(BaseTest.class);

    @BeforeMethod(alwaysRun = true)
    public void setup() {

        LOGGER.info("Starting browser setup");

        DriverManager.set(
                DriverFactory.create()
        );

        LOGGER.info("Browser launched successfully");
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup() {

        LOGGER.info("Closing browser");

        DriverManager.quit();

        LOGGER.info("Browser closed successfully");
    }
}