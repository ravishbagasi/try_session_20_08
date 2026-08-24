package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigManager;
import utils.ScreenShotUtil;

import java.time.Duration;

public class BaseTest {
	private static final Logger logger = LogManager.getLogger(BaseTest.class);
	private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	@BeforeMethod
	public void setup() {
		ConfigManager config = ConfigManager.getInstance();
		WebDriverManager.chromedriver().setup();
		WebDriver webDriver = new ChromeDriver();
		webDriver.manage().window().maximize();
		webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.set(webDriver);

		String baseUrl = config.getProperty("baseUrl");
		getDriver().get(baseUrl);
		logger.info("Browser launched successfully with URL {}", baseUrl);
	}

	public static WebDriver getDriver() {
		return driver.get();
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE) {
			String screenshotPath = ScreenShotUtil.capture(getDriver(), result.getName());
			logger.error("Test failed: {}. Screenshot saved at {}", result.getName(), screenshotPath);
		}

		WebDriver webDriver = getDriver();
		if (webDriver != null) {
			webDriver.quit();
		}
		driver.remove();
	}
}