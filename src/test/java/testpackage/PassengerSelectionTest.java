package testpackage;

import java.io.IOException;

import org.testng.annotations.Test;

import basepackage.BaseClass;
import pagepackage.PassengerSelection;

public class PassengerSelectionTest extends BaseClass{
	

	@Test(priority = 1)
	public void passengerSelectionTest() throws InterruptedException {

		PassengerSelection ps = new PassengerSelection(driver);
		ps.openPassenger();
		Thread.sleep(3000);


	}
	
	@Test(priority = 2)
	public void searchFlightsTest() throws InterruptedException, IOException {
		PassengerSelection ps = new PassengerSelection(driver);
		ps.clickSearchFlights();
		 ps.homePageScreenshotWithScroll();
		Thread.sleep(4000);

	}
	
	
}
