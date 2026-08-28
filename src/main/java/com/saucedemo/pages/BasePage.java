package com.saucedemo.pages;

import com.saucedemo.config.ConfigManager;
import com.saucedemo.utils.WaitUtils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WaitUtils wait;

    protected BasePage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WaitUtils(
                driver,
                ConfigManager.integer("explicitWaitSeconds")
        );
    }

    protected WebElement find(By locator) {
        return wait.visible(locator);
    }

    protected void click(By locator) {
        find(locator).click();
    }

    protected void type(By locator, String text) {

        WebElement element = find(locator);

        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return find(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        return find(locator).isDisplayed();
    }
}
    
    