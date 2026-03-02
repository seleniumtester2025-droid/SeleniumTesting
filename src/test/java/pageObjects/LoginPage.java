package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;

public class LoginPage {

	public WebDriver driver;
	
		public LoginPage(WebDriver driver) {
			this.driver = driver;
		}
	
	By userId = By.id("login1");
	By passwd = By.id("password");
	By toggle_passd = By.id("toggle-password");
	By loginButton = By.name("proceed");

	
	@DataProvider(name="dp")
	public static Object[][] testData(){
	
		return new Object[][] {
			{"user1", "passwd1"}, {"user2", "passwd2"}
			
		};
	}


public void enterUserId() {
	driver.findElement(userId).sendKeys("User1");
}

public void enterPassword() {
	driver.findElement(passwd).sendKeys("password1");
}

public void clickToggle_Passwd() {
	driver.findElement(toggle_passd).click();
}

public void clickLoginButton() {
	driver.findElement(loginButton).click();
}

}
