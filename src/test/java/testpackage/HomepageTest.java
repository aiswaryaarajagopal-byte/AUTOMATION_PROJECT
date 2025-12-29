package testpackage;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepackage.BaseClass;
import pagepackage.HomePage;

public class HomepageTest extends BaseClass {
	
	
	@Test(priority = 1)
	public void verifyHomePageTitle() throws IOException, InterruptedException {

		HomePage hp = new HomePage(driver);

		String actualTitle = hp.titleVerification();
		String expectedTitle = "Book Flights Online with Akasa Air at affordable fares.";
		

		Assert.assertEquals(actualTitle, expectedTitle);
		System.out.println("Title matched");

	}
	
	
	


}
