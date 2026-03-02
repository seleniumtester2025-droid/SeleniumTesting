package seleniumDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pageObjects.HomePage;
import pageObjects.LoginPage;

public class TestClass {

	public static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		
		driver.get("http://www.rediff.com");
		driver.manage().window().maximize();
		
		HomePage hp = new HomePage(driver);
			
		LoginPage lp = new LoginPage(driver);
		
		hp.clickSignInLink();
		lp.enterUserId();
		lp.enterPassword();
		lp.clickToggle_Passwd();
		lp.clickLoginButton();
		
	}

}
