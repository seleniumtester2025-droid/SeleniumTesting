package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
 
	By signInLink = By.linkText("Sign in");
	
	public WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}
	
	
	public void clickSignInLink() {
		driver.findElement(signInLink).click();
		
	}
	
}
