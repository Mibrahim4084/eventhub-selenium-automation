package test;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import basepkg.base;

public class eventsTest extends base{
	
	@Test(priority = 1)
	public void eventsNavigation() {
		ep.eventsNavClick();
		wait.until(ExpectedConditions.urlContains("events"));
		String currURL= driver.getCurrentUrl();
		String expURL = "https://eventhub.rahulshettyacademy.com/events";
		soft.assertEquals(currURL,expURL,"Event Nav Navigation Failed");
		soft.assertAll();
	}
	@Test(priority = 2)
	public void searchFunctionValidation() {
		ep.setSearch("dilli");
		wait.until(ExpectedConditions.urlContains("/events?search=dilli"));
		String currURL= driver.getCurrentUrl();
		String expURL ="https://eventhub.rahulshettyacademy.com/events?search=dilli";
		soft.assertEquals(currURL, expURL, "Search Validation Failed");
		soft.assertAll();
		
	}
	@Test(priority = 3)
	public void categoryFilterValidation() {
		ep.clearFiltersButtonClick();
		wait.until(ExpectedConditions.urlToBe("https://eventhub.rahulshettyacademy.com/events"));
		ep.categoriesFilterSelect("Concert");
		wait.until(ExpectedConditions.urlContains("/events?category=Concert"));
		String expURL="https://eventhub.rahulshettyacademy.com/events?category=Concert";
		String currURL=driver.getCurrentUrl();
		soft.assertEquals(currURL, expURL, "Category Filter Failed");
		soft.assertAll();
	}
	@Test(priority = 4)
	public void cityFilterValidation() {
		ep.clearFiltersButtonClick();
		wait.until(ExpectedConditions.urlToBe("https://eventhub.rahulshettyacademy.com/events"));
		ep.cityFilterSelect(1);
		wait.until(ExpectedConditions.urlContains("com/events?city=Mumbai"));
		String expURL="https://eventhub.rahulshettyacademy.com/events?city=Mumbai";
		String currURL= driver.getCurrentUrl();
		soft.assertEquals(currURL, expURL,"City Filter Failed");
		soft.assertAll();
	}
	@Test(priority = 5)
	public void bookNowButtonValidation() {
		ep.clearFiltersButtonClick();
		wait.until(ExpectedConditions.urlToBe("https://eventhub.rahulshettyacademy.com/events"));
		ep.bookNow();
		wait.until(ExpectedConditions.urlContains("/events/285"));
		String expURL="https://eventhub.rahulshettyacademy.com/events/285";
		String currURL=driver.getCurrentUrl();
		soft.assertEquals(currURL, expURL, "Book Now Redirection failed");
		soft.assertAll();
	}
	@Test(priority = 6)
	public void priceValidation() {
		ep.ticketQuantityIncrement();
	}
	
	@Test( priority = 7)
	public void bookingFormValidation() {
		wait.until(ExpectedConditions.elementToBeClickable((ep.confirmBookingButton)));
		ep.setBooking("abcd","abcd@gmail.com","9876543210");
		wait.until(ExpectedConditions.visibilityOfElementLocated(ep.confirmationMessageField));
		String confirmMessage = ep.getBookingMessage();
		soft.assertTrue(confirmMessage.contains("Booking Confirmed"),"Booking Failed");
		soft.assertAll();
	}
	
}
