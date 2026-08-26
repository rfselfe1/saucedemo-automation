package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    private WebDriver driver;

    private By backpackName =
        By.className("inventory_item_name");

    private By checkoutButton =
        By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isBackpackDisplayed() {
        return driver.findElement(backpackName)
                     .isDisplayed();
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton)
              .click();
    }
}