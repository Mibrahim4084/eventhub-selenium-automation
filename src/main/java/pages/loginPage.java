package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginPage {
	WebDriver driver;
	By emailInputField = By.id("email");
	By passwordInputField = By.id("password");
	By loginButtonField = By.id("login-btn");
	By registerAccountLink = By.xpath("/html/body/div[1]/div[2]/div[2]/div[2]/p/a");
	
	public loginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public boolean uiDisplay() {
		boolean emailField = driver.findElement(emailInputField).isDisplayed();
		boolean passwordField = driver.findElement(passwordInputField).isDisplayed();
		boolean loginButton = driver.findElement(loginButtonField).isDisplayed();
		return emailField && passwordField && loginButton;
	}
	
	public void registerLinkClick() {
		driver.findElement(registerAccountLink).click();
		
	}
	
	public void setInvalidLogin(String email, String password) {
		driver.findElement(emailInputField).clear();
		driver.findElement(emailInputField).sendKeys(email);
		driver.findElement(passwordInputField).clear();
		driver.findElement(passwordInputField).sendKeys(password);
		driver.findElement(loginButtonField).click();
	}
	public void setValidLogin() {
		driver.findElement(emailInputField).clear();
		driver.findElement(passwordInputField).clear();
		driver.findElement(emailInputField).sendKeys("muhammed@gmail.com");
		driver.findElement(passwordInputField).sendKeys("Abcde@321");
		driver.findElement(loginButtonField).click();
	}
	
	

}
