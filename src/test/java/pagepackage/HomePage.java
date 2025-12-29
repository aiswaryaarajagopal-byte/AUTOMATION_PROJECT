package pagepackage;

import org.openqa.selenium.WebDriver;

public class HomePage {
	WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
	}

	public String titleVerification() {
		return driver.getTitle();
	}

}
