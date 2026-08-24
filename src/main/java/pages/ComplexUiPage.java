package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ComplexUiPage {

	private final WebDriver driver;
	private final WebDriverWait wait;

	public ComplexUiPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}


	@FindBy(id = "openWindowBtn")
	private WebElement openWindowBtn;

	@FindBy(id = "frameHeading")
	private WebElement frameHeading;

	@FindBy(id = "windowHeading")
	private WebElement windowHeading;

	@FindBy(id = "alertBtn")
	private WebElement alertBtn;

	@FindBy(id = "dropdown")
	private WebElement dropdown;

	@FindBy(id = "uploadInput")
	private WebElement uploadInput;

	@FindBy(id = "uploadResult")
	private WebElement uploadResult;

	@FindBy(id = "doubleClickBtn")
	private WebElement doubleClickBtn;

	@FindBy(id = "doubleClickMessage")
	private WebElement doubleClickMessage;


	public String readFrameText() throws InterruptedException {
		driver.get(getLocalPageUrl());

		driver.switchTo().frame("demoFrame");

		wait.until(ExpectedConditions.visibilityOf(frameHeading));

		String text = frameHeading.getText();
		Thread.sleep(2000);
		driver.switchTo().defaultContent();

		return text;
	}

	public String openNewTabAndGetText() throws InterruptedException {

		driver.get(getLocalPageUrl());

		String parentHandle = driver.getWindowHandle();

		openWindowBtn.click();
		Thread.sleep(1000);

		wait.until(ExpectedConditions.numberOfWindowsToBe(2));

		for (String handle : driver.getWindowHandles()) {
			if (!handle.equals(parentHandle)) {
				driver.switchTo().window(handle);
				break;
			}
		}

		wait.until(ExpectedConditions.visibilityOf(windowHeading));

		String text = windowHeading.getText();
		System.out.println("New Window text is: " + text);
		Thread.sleep(2000);

		driver.close();

		driver.switchTo().window(parentHandle);

		return text;
	}

	public String handleAlert() throws InterruptedException {

		driver.get(getLocalPageUrl());

		alertBtn.click();

		Alert alert = wait.until(ExpectedConditions.alertIsPresent());

		String text = alert.getText();
		
		System.out.println("handleAlert text is: " + text);
		Thread.sleep(2000);

		alert.accept();

		return text;
	}

	public void selectDropdownValue(String visibleText) throws InterruptedException {

		driver.get(getLocalPageUrl());

		wait.until(ExpectedConditions.visibilityOf(dropdown));

		Select select = new Select(dropdown);

		select.selectByVisibleText(visibleText);
		Thread.sleep(2000);
	}

	public String uploadFile(String filePath) throws InterruptedException {

		driver.get(getLocalPageUrl());

		wait.until(ExpectedConditions.visibilityOf(uploadInput));

		uploadInput.sendKeys(filePath);

		wait.until(ExpectedConditions.visibilityOf(uploadResult));
		Thread.sleep(7000);

		return uploadResult.getText();
	}

	public String actionsClassDemo() throws InterruptedException {

		driver.get(getLocalPageUrl());
		Thread.sleep(4000);

		wait.until(ExpectedConditions.elementToBeClickable(doubleClickBtn));

		new Actions(driver).moveToElement(doubleClickBtn).doubleClick().perform();
		Thread.sleep(4000);

		wait.until(ExpectedConditions.textToBePresentInElement(doubleClickMessage, "double click"));
		
		Thread.sleep(2000);

		return doubleClickMessage.getText();
	}

	private String getLocalPageUrl() {
		return "file:///" + System.getProperty("user.dir") + "/src/test/resources/demo-ui.html".replace('\\', '/');
	}
}