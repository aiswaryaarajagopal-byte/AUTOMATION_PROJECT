package testpackage;

import org.testng.annotations.Test;

import basepackage.BaseClass;
import pagepackage.CookiePopup;

public class CookiePopupTest extends BaseClass {
	
	@Test(priority = 1)
	public void acceptCookiesTest() throws InterruptedException {

		CookiePopup cp = new CookiePopup(driver);
		cp.acceptCookiesIfPresent();
		Thread.sleep(4000);
	}

}
