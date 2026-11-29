package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class mybookingsPage {
	WebDriver driver;
	
	
	By myBookingsNavField=By.id("nav-bookings");
	public By clearAllBookingsField = By.xpath("/html/body/main/div/div[1]/div[2]/button");
	public By viewDetailsField = By.xpath("//*[@id=\"booking-card\"]/div[2]/a/button");
	By CancelBookingField=By.id("cancel-booking-btn");
	
	
	public mybookingsPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void bookingsNavigation() {
		driver.findElement(myBookingsNavField).click();
	}
	public boolean viewDetailsButtonStatus() {
		return driver.findElement(viewDetailsField).isEnabled();
		
	}
	public boolean cancelBookingButtonStatus() {
		return driver.findElement(CancelBookingField).isEnabled();
	}
	
	public void clearAllBookingsClick() {
		
		driver.findElement(clearAllBookingsField).click();
	}
	
	

}
