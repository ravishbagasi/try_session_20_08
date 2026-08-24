package tests;

import base.BaseTest;
import dataProvider.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.PageObjectFactory;

public class LoginSuccessTest extends BaseTest {
    private final PageObjectFactory pageFactory = new PageObjectFactory();

    @Test(dataProvider = "loginData", dataProviderClass = TestData.class)
    public void verifyLoginSuccess(String userName, String userPassword) throws InterruptedException {
        LoginPage loginPage = pageFactory.createLoginPage(getDriver());
        loginPage.login(userName, userPassword);

        HomePage homePage = pageFactory.createHomePage(getDriver());
        Assert.assertTrue(
                homePage.getTitle().length() > 0,
                "Home page title should be displayed after successful login."
        );
    }
}
