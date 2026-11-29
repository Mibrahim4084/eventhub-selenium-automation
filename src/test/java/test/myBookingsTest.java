package test;


import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import basepkg.base;

public class myBookingsTest extends base{
	
	@Test(priority = 1)
	public void bookingsPageNavigation() {
		bp.bookingsNavigation();
		wait.until(ExpectedConditions.urlContains("/bookings"));
		soft.assertEquals(driver.getCurrentUrl(), "https://eventhub.rahulshettyacademy.com/bookings", "My Bookings Redirection Failed");
		soft.assertAll();
		
	}
	@Test(priority = 2)
	public void viewDetailsButtonValidation() {
		wait.until(ExpectedConditions.elementToBeClickable(bp.viewDetailsField));
		boolean viewButtonValue= bp.viewDetailsButtonStatus();
		soft.assertTrue(viewButtonValue,"View Details Button is disabled");
		soft.assertAll();
	}
	@Test (priority = 3)
	public void cancelButtonValidation() {
		wait.until(ExpectedConditions.elementToBeClickable(bp.viewDetailsField));
		boolean cancelButtonValue=bp.cancelBookingButtonStatus();
		soft.assertTrue(cancelButtonValue, "Cancel Button is disabled");
		soft.assertAll();
	}
	@Test(priority = 4)
	public void clearBookingsFunction() {
		bp.clearAllBookingsClick();
		wait.until(ExpectedConditions.alertIsPresent());
		driver.switchTo().alert().accept();
	}

}
