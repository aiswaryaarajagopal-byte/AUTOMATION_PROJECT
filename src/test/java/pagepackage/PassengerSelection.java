package pagepackage;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PassengerSelection {

	WebDriver driver;
	WebDriverWait wait;

	public PassengerSelection(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	By passengerDropdown = By.xpath("//*[@aria-label='Passengers']");
	By childrenPlusButton = By.xpath("//button[@aria-label='Children Plus']");
	By doneButton = By.xpath("//button[normalize-space()='Done']");

	By searchFlightsButton = By.xpath("//button[@name='Search Flights']");
	WebElement searchFlightsButton1;

	public void clickSearchFlights() throws InterruptedException {

		wait.until(ExpectedConditions.elementToBeClickable(searchFlightsButton)).click();
		System.out.println("Search Flights button clicked");
		Thread.sleep(4000);
	}

	public void openPassenger() throws InterruptedException {

		wait.until(ExpectedConditions.elementToBeClickable(passengerDropdown)).click();
		Thread.sleep(4000);

		wait.until(ExpectedConditions.elementToBeClickable(childrenPlusButton)).click();
		System.out.println("Children count increased");
		Thread.sleep(4000);

		wait.until(ExpectedConditions.elementToBeClickable(doneButton)).click();
		Thread.sleep(4000);

		System.out.println("Passenger dropdown opened and closed successfully");
	}

	public void homePageScreenshotWithScroll() throws IOException, InterruptedException {

		File s1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s1, new File("screenshots/HomePage_BeforeScroll.png"));
		System.out.println("Home page screenshot before scroll taken");

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,2500)");
		Thread.sleep(3000);

		File s2 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s2, new File("screenshots/HomePage_AfterScroll.png"));
		System.out.println("Home page screenshot after scroll taken");
	}
}
