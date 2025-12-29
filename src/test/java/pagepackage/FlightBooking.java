
package pagepackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlightBooking {

	WebDriver driver;
	WebDriverWait wait;

	public FlightBooking(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	@FindBy(xpath = ("//*[@id=\"__next\"]/div/div/div[2]/div/main/div[1]/section/div[3]/div/div/div[2]/div/div/div/div[2]/div[1]/div/label"))
	WebElement fromField;

	@FindBy(xpath = ("//*[@id=\"BOM\"]/div[1]/span"))
	WebElement fromAirport;

	@FindBy(xpath = ("//*[@id=\"__next\"]/div/div/div[2]/div/main/div[1]/section/div[3]/div/div/div[2]/div/div/div/div[2]/div[2]/div/label"))
	WebElement toField;

	@FindBy(xpath = ("//*[@id=\"AUH\"]/div[1]/span"))
	WebElement toAirport;

	@FindBy(xpath = "//*[@aria-label='Passengers']")
	WebElement passengerDropdown;

	@FindBy(xpath = "//button[normalize-space()='Done']")
	WebElement doneButton;

	public void selectfromField() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(fromField)).click();
		wait.until(ExpectedConditions.visibilityOf(fromAirport)).click();
		System.out.println("From Airport selected");
		Thread.sleep(4000);
	}

	public void selecttoFiled() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(toField)).click();
		wait.until(ExpectedConditions.visibilityOf(toAirport)).click();
		System.out.println("To airport selected");
		Thread.sleep(4000);
	}

	

}
