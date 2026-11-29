package test;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import basepkg.base;

public class homeTest extends base{
	
	@Test(priority = 1)
	public void browseButtonValidation() {
		wait.until(ExpectedConditions.elementToBeClickable(hp.browseEventsField));
		hp.browseEventsClick();
		wait.until(ExpectedConditions.urlContains("events"));
		String currentURL = driver.getCurrentUrl();
		String expURL = "https://eventhub.rahulshettyacademy.com/events";
		soft.assertEquals(currentURL, expURL);
		soft.assertAll();
	}
	
	@Test(priority = 2)
	public void myBookingsButtonValidation() {
		driver.get(homeURL);
		wait.until(ExpectedConditions.elementToBeClickable(hp.browseEventsField));
		hp.myBookingsClick();
		wait.until(ExpectedConditions.urlContains("bookings"));
		String currentURL = driver.getCurrentUrl();
		String expURL = "https://eventhub.rahulshettyacademy.com/bookings";
		soft.assertEquals(currentURL, expURL );
		soft.assertAll();
	}
	
	@Test(priority = 3)
	public void viewAllValidation() {
		driver.get(homeURL);
		wait.until(ExpectedConditions.elementToBeClickable(hp.browseEventsField));
		hp.viewAllClick();
		wait.until(ExpectedConditions.urlContains("events"));
		String currentURL = driver.getCurrentUrl();
		String expURL = "https://eventhub.rahulshettyacademy.com/events";
		soft.assertEquals(currentURL, expURL);
		soft.assertAll();
		
	}
	@Test(priority = 4)
	public void exploreButtonValidation() {
		driver.get(homeURL);
		wait.until(ExpectedConditions.elementToBeClickable(hp.browseEventsField));
		hp.exploreAllEventsButtonClick();
		wait.until(ExpectedConditions.urlContains("events"));
		String currentUrl = driver.getCurrentUrl();
		String expURL = "https://eventhub.rahulshettyacademy.com/events";
		soft.assertEquals(currentUrl, expURL);
		soft.assertAll();
	}
	
	@Test(priority = 5)
	public void bookNowButtonValidation() {
		driver.get(homeURL);
		wait.until(ExpectedConditions.elementToBeClickable(hp.browseEventsField));
		hp.clickBookNow();
		wait.until(ExpectedConditions.urlContains("/events/285"));
		String currentURL = driver.getCurrentUrl();
		String expURL = "https://eventhub.rahulshettyacademy.com/events/285";
		soft.assertEquals(currentURL, expURL);
		driver.get(homeURL);
		wait.until(ExpectedConditions.elementToBeClickable(hp.browseEventsField));
		soft.assertAll();
	}

}
