package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class InventoryPage extends BasePage {

    private final By title =
            By.cssSelector(".title");

    private final By backpackAddToCart =
            By.id("add-to-cart-sauce-labs-backpack");

    private final By cartBadge =
            By.cssSelector(".shopping_cart_badge");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {

        wait.urlContains("inventory.html");

        return isDisplayed(title)
                && getText(title).equals("Products");
    }

    public void addBackpackToCart() {
        click(backpackAddToCart);
    }

    public String getCartCount() {
        return getText(cartBadge);
    }
}