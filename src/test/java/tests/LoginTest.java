package tests;

import base.BaseTest;
import dataProvider.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.PageObjectFactory;
import utils.ConfigManager;

public class LoginTest extends BaseTest {
	private final PageObjectFactory pageFactory = new PageObjectFactory();

	@Test(dataProvider = "loginData", dataProviderClass = TestData.class)
	public void verifyLogin(String userName, String userPassword) throws InterruptedException {
		ConfigManager config = ConfigManager.getInstance();
		String baseUrl = config.getProperty("baseUrl");
		getDriver().get(baseUrl);

		LoginPage lp = pageFactory.createLoginPage(getDriver());
		lp.login(userName, userPassword);

		HomePage hp = pageFactory.createHomePage(getDriver());
		Assert.assertTrue(hp.getTitle().length() > 0);
	}
}