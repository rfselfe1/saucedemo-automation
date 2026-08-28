package com.saucedemo.tests;

import com.saucedemo.config.ConfigManager;
import com.saucedemo.driver.DriverManager;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.JsonReader;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("SauceDemo Web UI")
public final class LoginTest extends BaseTest {

    @Test(groups = "smoke")
    @Feature("Authentication")
    @Story("Valid login")
    @Severity(SeverityLevel.CRITICAL)
    public void validUserCanLogin() {

        String username = JsonReader.getValue(
                "loginData.json",
                "validUser",
                "username"
        );

        String password = JsonReader.getValue(
                "loginData.json",
                "validUser",
                "password"
        );

        var inventory = new LoginPage(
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
                "Inventory page was not displayed after login."
        );
    }
    
    @Test
    @Feature("Authentication")
    @Story("Locked-out user")
    @Severity(SeverityLevel.CRITICAL)
    public void lockedOutUserCannotLogin() {

        LoginPage loginPage =
                new LoginPage(DriverManager.get())
                        .open(ConfigManager.get("baseUrl"));

        loginPage.loginAs(
                "locked_out_user",
                "secret_sauce"
        );

        Assert.assertTrue(
                loginPage.getErrorMessage()
                        .contains("Sorry, this user has been locked out"),
                "Expected locked-out error message was not displayed."
        );
    }
    
    @Test
    @Feature("Authentication")
    @Story("Invalid password")
    @Severity(SeverityLevel.NORMAL)
    public void invalidPasswordIsRejected() {

        LoginPage loginPage =
                new LoginPage(DriverManager.get())
                        .open(ConfigManager.get("baseUrl"));

        loginPage.loginAs(
                "standard_user",
                "wrong_password"
        );

        Assert.assertTrue(
                loginPage.getErrorMessage()
                        .contains("Username and password do not match"),
                "Expected invalid credentials error message was not displayed."
        );
    }
    
    @Test
    @Feature("Authentication")
    @Story("Blank username validation")
    @Severity(SeverityLevel.NORMAL)
    public void blankUsernameIsRejected() {

        LoginPage loginPage =
                new LoginPage(DriverManager.get())
                        .open(ConfigManager.get("baseUrl"));

        loginPage.loginAs(
                "",
                "secret_sauce"
        );

        Assert.assertTrue(
                loginPage.getErrorMessage()
                        .contains("Username is required"),
                "Expected username required error message was not displayed."
        );
    }
}
