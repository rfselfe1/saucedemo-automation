package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    private WebDriver driver;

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
    }

    public void enterCustomerDetails(
            String first,
            String last,
            String postcode) {

        driver.findElement(firstName)
              .sendKeys(first);

        driver.findElement(lastName)
              .sendKeys(last);

        driver.findElement(postalCode)
              .sendKeys(postcode);

        driver.findElement(continueButton)
        .click();
    }
}