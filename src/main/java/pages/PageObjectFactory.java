package pages;

import org.openqa.selenium.WebDriver;

public class PageObjectFactory {
    public LoginPage createLoginPage(WebDriver driver) {
        return new LoginPage(driver);
    }

    public HomePage createHomePage(WebDriver driver) {
        return new HomePage(driver);
    }
}
