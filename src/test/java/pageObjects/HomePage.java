package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
 
	By icon = By.id("prof_icon");
	
	public WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}
	
	
	public void clickSignInLink() {
		driver.findElement(icon).click();
		
	}
	
}
