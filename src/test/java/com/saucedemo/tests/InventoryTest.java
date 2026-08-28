package com.saucedemo.tests;

import com.saucedemo.config.ConfigManager;
import com.saucedemo.driver.DriverManager;
import com.saucedemo.pages.LoginPage;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

import org.testng.Assert;
import org.testng.annotations.Test;

public final class InventoryTest extends BaseTest {

    @Test
    @Feature("Inventory")
    @Story("Add product to cart")
    @Severity(SeverityLevel.CRITICAL)
    public void userCanAddBackpackToCart() {

        var inventoryPage =
                new LoginPage(DriverManager.get())
                        .open(ConfigManager.get("baseUrl"))
                        .loginAs(
                                ConfigManager.get("username"),
                                ConfigManager.get("password")
                        );

        inventoryPage.addBackpackToCart();

        Assert.assertEquals(
                inventoryPage.getCartCount(),
                "1",
                "Cart badge should show 1 item."
        );
    }
}
