package test;




import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import basepkg.base;

public class loginTest extends base {
	
	@Test(priority = 1)
	public void uiDisplayValidation() {
		
		soft.assertEquals(lp.uiDisplay(), true);
		soft.assertAll();
		
	}
	
	@Test(priority = 2)
	public void registerRedirectionValidation() {
		lp.registerLinkClick();
		wait.until(ExpectedConditions.urlContains("/register"));
		String currentURL = driver.getCurrentUrl();
		String expURL= "https://eventhub.rahulshettyacademy.com/register";		
		soft.assertEquals(currentURL, expURL);
		soft.assertAll();
	}
	
	
	@Test(dataProvider = "loginData", priority = 3)
	public void invalidLogin(String email, String password) {
		driver.get(loginURL);
		wait.until(ExpectedConditions.elementToBeClickable(By.id("password")));
		lp.setInvalidLogin(email, password);
		String currentURL = driver.getCurrentUrl();
		String expURL = "https://eventhub.rahulshettyacademy.com/login";
		soft.assertEquals(currentURL, expURL, "Invalid Login");
		soft.assertAll();
		
	}
	@Test(priority = 4)
	public void validLogin(){
		driver.get(loginURL);
		lp.setValidLogin();
		wait.until(ExpectedConditions.urlToBe("https://eventhub.rahulshettyacademy.com/"));
		String currURL=driver.getCurrentUrl();
		String expURL="https://eventhub.rahulshettyacademy.com/";
		soft.assertEquals(currURL, expURL);
		soft.assertAll();
		
	}
	

}
