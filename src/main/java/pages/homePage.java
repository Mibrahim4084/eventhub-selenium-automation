package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class homePage {
	WebDriver driver;
	Actions act;
	public By browseEventsField = By.partialLinkText("Browse Events");
	By myBookingsField = By.partialLinkText("My Bookings");
	By viewAllField = By.partialLinkText("View all");
	By exploreAllEventsField = By.partialLinkText("Explore All Events");
	By bookNowButtonField = By.xpath("//*[@id=\"book-now-btn\"]");
	
	
	public homePage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void browseEventsClick() {
		driver.findElement(browseEventsField).click();
		
	}
	public void myBookingsClick() {
		driver.findElement(myBookingsField).click();
	}
	public void viewAllClick() {
		driver.findElement(viewAllField).click();
	}
	
	public void exploreAllEventsButtonClick() {
		act=new Actions(driver);
		WebElement exploreButton = driver.findElement(exploreAllEventsField);
		act.scrollToElement(exploreButton).perform();
		exploreButton.click();
	}
	
	public void clickBookNow() {
		driver.findElement(bookNowButtonField).click();
	}

}
