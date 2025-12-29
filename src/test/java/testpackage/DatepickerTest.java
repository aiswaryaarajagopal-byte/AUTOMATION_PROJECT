package testpackage;

import org.testng.annotations.Test;

import basepackage.BaseClass;
import pagepackage.Datepicker;

public class DatepickerTest extends BaseClass {
	
	
	@Test(priority = 1)

	public void Datepickerpgm() throws InterruptedException {

		Datepicker dp = new Datepicker(driver);
		dp.selectDepartureDate("December 2025", "25");
		dp.selectReturnDate("January 2026", "5");
		Thread.sleep(4000);
	}


}
