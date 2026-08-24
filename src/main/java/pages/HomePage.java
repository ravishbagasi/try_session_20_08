package pages;

import org.openqa.selenium.WebDriver;

public class HomePage {
	WebDriver d;

	public HomePage(WebDriver d) {
		this.d = d;
	}

	public String getTitle() {
		return d.getTitle();
	}
}