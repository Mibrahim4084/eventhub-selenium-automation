package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class eventsPage {
	WebDriver driver;
	By eventsNavField = By.id("nav-events");
	By searchInputField = By.xpath("/html/body/main/div/div[2]/div/div[1]/input");
	By categoriesFilterField = By.xpath("/html/body/main/div/div[2]/div/div[2]/select");
	By cityFilterField = By.xpath("/html/body/main/div/div[2]/div/div[3]/select");
	By clearFiltersField = By.xpath("/html/body/main/div/div[2]/div/button");
	By addNewEventButtonField = By.xpath("/html/body/main/div/div[4]/a/button");
	By booknowButtonField = By.xpath("//*[@id=\"book-now-btn\"]");
	By fullnameField = By.id("customerName");
	By emailField = By.id("customer-email");
	By phoneField = By.id("phone");
	By totalPriceField = By.xpath("/html/body/main/div/div/div[2]/div/form/div[5]/div[2]/span[2]");
	By ticketQuantityPlusButton = By.xpath("/html/body/main/div/div/div[2]/div/form/div[1]/div/button[2]");
	By ticketQuantityMinusButton =By.xpath("/html/body/main/div/div/div[2]/div/form/div[1]/div/button[1]");
	public  By confirmBookingButton = By.id("confirm-booking");
	public By confirmationMessageField=By.className("text-xl");
	
	public eventsPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void eventsNavClick() {
		driver.findElement(eventsNavField).click();
	}
	
	public void setSearch(String Text) {
		driver.findElement(searchInputField).sendKeys(Text);
	}
	public void clearFiltersButtonClick() {
		driver.findElement(clearFiltersField).click();
	}
	
	public void categoriesFilterSelect(String text) {
		WebElement categoriesDropDown = driver.findElement(categoriesFilterField);
		Select select=new Select(categoriesDropDown);
		select.selectByContainsVisibleText(text);
		
	}
	
	public void cityFilterSelect(int index) {
		WebElement cityDropdown =driver.findElement(cityFilterField);
		Select select= new Select(cityDropdown);
		select.selectByIndex(index);
	}
	public void bookNow() {
		WebElement bookNowButton =driver.findElement(booknowButtonField);
		bookNowButton.click();
	}
	
	public void setBooking(String name, String email, String phone ) {
		WebElement fNameInput = driver.findElement(fullnameField);
		WebElement emailInput = driver.findElement(emailField);
		WebElement phoneInput = driver.findElement(phoneField);
		
//		fNameInput.clear();
		fNameInput.sendKeys(name);
//		emailInput.clear();
		emailInput.sendKeys(email);
//		phoneInput.clear();
		phoneInput.sendKeys(phone);
		driver.findElement(confirmBookingButton).click();
				
	}
	public String getBookingMessage() {
		String message=driver.findElement(confirmationMessageField).getText();
		return message;
	}
	
	public void ticketQuantityIncrement() {
		
		driver.findElement(ticketQuantityPlusButton).click();
		
		
	}
	public void getTotalPrice() {
		WebElement totalPrice = driver.findElement(totalPriceField);
		String totalPriceAmount = totalPrice.getText();
	}
	
	public void ticketQuantityDecrement() {
		
		driver.findElement(ticketQuantityMinusButton).click();
		
	}
	
	

}
