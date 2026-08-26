package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutCompletePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By confirmationMessage =
        By.className("complete-header");

    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(10)
        );
    }

    public boolean isConfirmationDisplayed() {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                confirmationMessage
            )
        );

        return driver.findElement(confirmationMessage)
                     .isDisplayed();
    }
}