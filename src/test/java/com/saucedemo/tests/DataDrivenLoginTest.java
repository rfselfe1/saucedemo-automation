package com.saucedemo.tests;

import com.saucedemo.config.ConfigManager;
import com.saucedemo.driver.DriverManager;
import com.saucedemo.pages.LoginPage;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public final class DataDrivenLoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return new Object[][] {
                {
                        "standard_user",
                        "secret_sauce"
                },
                {
                        "problem_user",
                        "secret_sauce"
                },
                {
                        "performance_glitch_user",
                        "secret_sauce"
                }
        };
    }

    @Test(dataProvider = "loginData")
    public void usersCanLogin(
            String username,
            String password
    ) {

        var inventory =
                new LoginPage(
                        DriverManager.get()
                )
                        .open(
                                ConfigManager.get("baseUrl")
                        )
                        .loginAs(
                                username,
                                password
                        );

        Assert.assertTrue(
                inventory.isLoaded(),
                "Login failed for: " + username
        );
    }
}