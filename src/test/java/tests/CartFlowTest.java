package tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;

public class CartFlowTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    void userCanAddBackpackAndOpenCheckout() {

        driver.get("https://www.saucedemo.com");

        LoginPage loginPage =
            new LoginPage(driver);

        InventoryPage inventoryPage =
            new InventoryPage(driver);

        CartPage cartPage =
            new CartPage(driver);

        loginPage.login(
            "standard_user",
            "secret_sauce"
        );

        inventoryPage.addBackpackToCart();

        inventoryPage.openCart();

        assertTrue(
            cartPage.isBackpackDisplayed()
        );

        cartPage.clickCheckout();
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}