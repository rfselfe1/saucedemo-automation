package tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.CheckoutOverviewPage;
import pages.CheckoutCompletePage;
import org.openqa.selenium.chrome.ChromeOptions;

import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;
import pages.CheckoutPage;

public class CartFlowTest {

    private WebDriver driver;
    
    @BeforeEach
    void setUp() {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--disable-notifications");
        options.addArguments("--disable-save-password-bubble");
        options.addArguments(
            "--disable-features=PasswordLeakDetection,PasswordManagerLeakDetection"
        );

        options.setExperimentalOption(
            "prefs",
            java.util.Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false,
                "profile.password_manager_leak_detection", false
            )
        );

        driver = new ChromeDriver(options);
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
        		
        		CheckoutCompletePage completePage =
        			    new CheckoutCompletePage(driver);

        			assertTrue(
        			    completePage.isConfirmationDisplayed()
        			);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
