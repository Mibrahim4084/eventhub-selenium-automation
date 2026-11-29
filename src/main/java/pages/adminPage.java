package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class adminPage {
	WebDriver driver;
	
	By adminNavField=By.xpath("/html/body/nav/div/div/div/div[1]/button");
	public By manageEventsField=By.xpath("/html/body/nav/div/div/div/div[1]/div/a[1]");
	By manageBookingsField=By.xpath("/html/body/nav/div/div/div/div[1]/div/a[2]");
	//Manage Events Form
	By eventTitleInputField=By.id("event-title-input");
	By eventDescriptionField=By.cssSelector("[placeholder='Describe the event…']");
	By categoryDropDownField=By.id("category");
	By cityField=By.id("city");
	By venueField=By.id("venue");
	By datePickerField=By.id("event-date-&-time");
	By priceField=By.id("price-($)");
	By totalSeatsField=By.id("total-seats");
	By imageURLField=By.id("image-url-(optional)");
	By addEventButton=By.id("add-event-btn");
	By logOutButton=By.id("logout-btn");
	
	
	public adminPage(WebDriver driver) {
		this.driver=driver;
	}
	public void adminNavClick() {
		driver.findElement(adminNavField).click();
	}
	public void manageEventsClick() {
		driver.findElement(manageEventsField).click();
	}
	public void setEventForm() {
		driver.findElement(eventTitleInputField).sendKeys("Full Stack Web Development Workshop");
		driver.findElement(eventDescriptionField).sendKeys("A hands-on workshop covering HTML, CSS, JavaScript and React, with practical coding exercises and project development.");
		WebElement category= driver.findElement(categoryDropDownField);
		Select select=new Select(category);
		select.selectByContainsVisibleText("Workshop");
		driver.findElement(cityField).sendKeys("Bengaluru");
		driver.findElement(venueField).sendKeys("The Hive, Koramangala, Bengaluru");
		//date
		driver.findElement(datePickerField).sendKeys("25122026", Keys.TAB, "1030A");
		driver.findElement(priceField).sendKeys("25.00");
		driver.findElement(totalSeatsField).sendKeys("100");
	}
	
		
	
	public void addEventButtonClick() {
		driver.findElement(addEventButton).click();
	}
	
	public void logOutButtonClick() {
		driver.findElement(logOutButton).click();
	}
	

}
