
package pagepackage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Datepicker {

	WebDriver driver;
	WebDriverWait wait;

	public Datepicker(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	By departureDateInput = By.xpath("//input[@placeholder='Departure date']");
	By returnDateInput = By.xpath("//button[@aria-label='Add return trip']");

	By monthYearText = By.xpath("//h2[@class='react-datepicker__current-month']");
	By nextMonthBtn = By.xpath("//button[@aria-label='Next Month']");
	By enabledDates = By.xpath("//div[contains(@class,'react-datepicker__day') and @aria-disabled='false']");

	private void selectDateFromCalendar(String expectedMonthYear, String expectedDay) {

		while (true) {
			String month = wait.until(ExpectedConditions.visibilityOfElementLocated(monthYearText)).getText();

			if (month.equalsIgnoreCase(expectedMonthYear)) {
				break;
			} else {
				wait.until(ExpectedConditions.elementToBeClickable(nextMonthBtn)).click();
			}
		}

		List<WebElement> dates = driver.findElements(enabledDates);

		for (WebElement d : dates) {
			if (d.getText().equals(expectedDay)) {
				d.click();
				break;
			}
		}
	}

	public void selectDepartureDate(String monthYear, String day) {

		wait.until(ExpectedConditions.elementToBeClickable(departureDateInput)).click();
		selectDateFromCalendar(monthYear, day);

		System.out.println("Departure date selected");
	}

	public void selectReturnDate(String monthYear, String day) {

		wait.until(ExpectedConditions.elementToBeClickable(returnDateInput)).click();
		selectDateFromCalendar(monthYear, day);

		System.out.println("Return date selected");
	}
	
	
	
	
}
