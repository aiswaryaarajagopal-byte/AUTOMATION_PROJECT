
package pagepackage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CookiePopup {

	WebDriver driver;
	WebDriverWait wait;

	public CookiePopup(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	@FindBy(xpath = "//button[normalize-space()='Accept cookies']")
	WebElement acceptCookiesBtn;

	public void acceptCookiesIfPresent() {
		try {
			wait.until(ExpectedConditions.visibilityOf(acceptCookiesBtn));
			acceptCookiesBtn.click();
			System.out.println("Cookies accepted");
		} catch (Exception e) {
			System.out.println("Cookie popup not displayed");
		}
	}
}
