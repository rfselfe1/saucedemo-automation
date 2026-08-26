package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By firstName =
        By.id("first-name");

    private By lastName =
        By.id("last-name");

    private By postalCode =
        By.id("postal-code");

    private By continueButton =
        By.id("continue");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;

        this.wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(10)
        );
    }

    public void enterCustomerDetails(
            String first,
            String last,
            String postcode) {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(firstName)
        );

        driver.findElement(firstName)
              .sendKeys(first);

        driver.findElement(lastName)
              .sendKeys(last);

        driver.findElement(postalCode)
              .sendKeys(postcode);

        driver.findElement(continueButton)
              .click();

        wait.until(
            ExpectedConditions.urlContains("checkout-step-two")
        );
    }
}