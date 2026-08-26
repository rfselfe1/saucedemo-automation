package tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pages.CheckoutOverviewPage;

import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;
import pages.CheckoutPage;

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
        
        CheckoutPage checkoutPage =
        	    new CheckoutPage(driver);

        	checkoutPage.enterCustomerDetails(
        	    "James",
        	    "Bond",
        	    "12345"
        	);

        	assertTrue(
        	    driver.getCurrentUrl().contains("checkout-step-two")
        	);
        	
        	assertTrue(
        		    driver.getCurrentUrl().contains("checkout-step-two")
        		);
        	
        	CheckoutOverviewPage overviewPage =
        		    new CheckoutOverviewPage(driver);

        		overviewPage.finishCheckout();
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
