package com.saucedemo.listeners;

import com.saucedemo.config.ConfigManager;
import com.saucedemo.driver.DriverManager;
import com.saucedemo.reporting.ExtentManager;
import com.saucedemo.utils.ScreenshotUtils;

import io.qameta.allure.Allure;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

public final class TestListener
        implements ITestListener, ISuiteListener {

    private static final Logger LOG =
            LogManager.getLogger(TestListener.class);

    @Override
    public void onStart(ISuite suite) {

        LOG.info("Test suite started: {}", suite.getName());

        ExtentManager.init(
                ConfigManager.get("reportType"),
                ConfigManager.get("extentReportDirectory")
        );
    }

    @Override
    public void onTestStart(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        ExtentManager.start(testName);

        LOG.info("Starting test: {}", testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        ExtentManager.pass("Test passed");

        LOG.info("Test passed: {}", testName);
    }

    @Override
    public void onTestFailure(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        LOG.error(
                "Test failed: {}",
                testName,
                result.getThrowable()
        );

        Path screenshot = ScreenshotUtils.capture(
                DriverManager.get(),
                ConfigManager.get("screenshotDirectory"),
                testName
        );

        ExtentManager.fail(
                String.valueOf(result.getThrowable()),
                screenshot.toString()
        );

        try (InputStream inputStream =
                     Files.newInputStream(screenshot)) {

            Allure.addAttachment(
                    "Failure screenshot",
                    "image/png",
                    inputStream,
                    ".png"
            );

        } catch (IOException e) {

            LOG.error(
                    "Failed to attach screenshot to Allure",
                    e
            );
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        LOG.warn("Test skipped: {}", testName);
    }

    @Override
    public void onFinish(ISuite suite) {

        ExtentManager.flush();

        LOG.info("Test suite finished: {}", suite.getName());
    }
}

