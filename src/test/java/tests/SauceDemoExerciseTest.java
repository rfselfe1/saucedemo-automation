package tests;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SauceDemoExerciseTest {
	private WebDriver driver;
	
	@BeforeEach
	void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@Test
	void completeSauceDemoExercise() {
		driver.get("https://www.saucedemo.com");
		
		driver.findElement(By.id("user-name"))
		      .sendKeys("standard_user");
		
		driver.findElement(By.id("password"))
	      .sendKeys("secret_sauce");
		
		driver.findElement(By.id("login-button"))
		  .click();
		
		WebElement productsTitle = 
				driver.findElement(By.className("title"));
			
		assertTrue(productsTitle.isDisplayed());
		
		driver.findElement(
			    By.id("add-to-cart-sauce-labs-backpack")
			).click();
		
		driver.findElement(
			    By.className("shopping_cart_link")
			).click();
		
		WebElement cartProduct =
			    driver.findElement(By.className("inventory_item_name"));

			assertTrue(cartProduct.isDisplayed());
				
	}
	
	@AfterEach
	void teardown() {
		if (driver != null) {
			driver.quit();
		
		}
	}

}
