package test;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import basepkg.base;

public class adminTest extends base {
	@Test(priority = 1)
	public void manageEventNavigation() {
		ap.adminNavClick();
		wait.until(ExpectedConditions.elementToBeClickable(ap.manageEventsField));
		ap.manageEventsClick();
		String currURL= driver.getCurrentUrl();
		String expURL= "https://eventhub.rahulshettyacademy.com/admin/events";
		soft.assertEquals(currURL, expURL, "Manage event redirection issue");
		soft.assertAll();
				
	}
	
	@Test(priority = 2)
	public void addEvent() {
		ap.setEventForm();
		ap.addEventButtonClick();
		
	}
	@Test(priority=3)
	public void logout() {
		ap.logOutButtonClick();
		wait.until(ExpectedConditions.urlContains("login"));
		String expURL="https://eventhub.rahulshettyacademy.com/login";
		soft.assertEquals(driver.getCurrentUrl(), expURL);
		soft.assertAll();
	}
	
	
	

}
