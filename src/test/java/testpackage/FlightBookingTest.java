package testpackage;

import org.testng.annotations.Test;

import basepackage.BaseClass;
import pagepackage.CookiePopup;
import pagepackage.FlightBooking;

public class FlightBookingTest extends BaseClass {

	

	@Test(priority = 1)
	public void selectFromOnly() throws InterruptedException {

		FlightBooking fb = new FlightBooking(driver);
		fb.selectfromField();
		fb.selecttoFiled();
		Thread.sleep(4000);

	}

}
