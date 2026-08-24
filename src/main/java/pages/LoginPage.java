package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class LoginPage {
	private WebDriver driver;
	
	
	public LoginPage(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "username")
	WebElement username;
	
	@FindBy(xpath = "//input[@type='password']")
	WebElement password;
	
	@FindBy(id = "submit")
	WebElement submit;

	public void login(String userName, String userPassword) throws InterruptedException {
		username.sendKeys(userName);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys(userPassword);
		Thread.sleep(3000);
//		password.sendKeys(p);
		submit.click();
		Thread.sleep(3000);
	}
}