package basepkg;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pages.adminPage;
import pages.eventsPage;
import pages.homePage;
import pages.loginPage;
import pages.mybookingsPage;
import utils.excelutils;

public class base {
	public static WebDriver driver;
	public static WebDriverWait wait;
	public static SoftAssert soft;
	
	
	public static String homeURL ="https://eventhub.rahulshettyacademy.com/";
	
	
	public static loginPage lp;
	public static homePage hp;
	public static eventsPage ep;
	public static mybookingsPage bp;
	public static adminPage ap;
	
	
	public static ExtentSparkReporter reporter;
	public static ExtentReports extent;
	public static ExtentTest test;
	
	
	
	public String loginURL= "https://eventhub.rahulshettyacademy.com/login";
	
	
	@BeforeTest
	public void setup() {
		
		reporter=new ExtentSparkReporter("./Reports/EHreport.html");
		reporter.config().setDocumentTitle("EventHub Automation Report");
		reporter.config().setReportName("EventHub E2E Test Suite");
		reporter.config().setTheme(Theme.DARK);

		
		
		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Muhammed");
		extent.setSystemInfo("OS", "Windows 11");
		extent.setSystemInfo("Browser", "Chrome");
		extent.setSystemInfo("App", "EventHub");
		
		
		driver=new ChromeDriver();
		driver.get(loginURL);
		driver.manage().window().maximize();
		
	}
	
	
	@BeforeMethod
	public void methodSetup(Method mthd) {
		wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		soft=new SoftAssert();
		
		test=extent.createTest(mthd.getName());
		
		
		lp=new loginPage(driver);
		hp=new homePage(driver);
		ep=new eventsPage(driver);
		bp=new mybookingsPage(driver);
		ap=new adminPage(driver);
		
	}
	
	@DataProvider(name = "loginData")
	public static Object[][] getLoginData() throws IOException{
		String path= "D:\\Selenium Project\\EventHub.xlsx";
		
		return excelutils.getCellData(path,"loginVal" );
	}
	@DataProvider(name="bookingForm")
	public static Object[][] getBookingData() throws IOException{
		String path="D:\\Selenium Project\\EventHub.xlsx";
		
		return excelutils.getCellData(path, "bookingdata");
	}
	
	
	public static String screenshotMethod(WebDriver driver, String screenshotName) throws IOException {
		File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String destination= "./Screenshot/"+screenshotName+".png";
		FileHandler.copy(src, new File(destination));
		return destination;
	}
	
	
	@AfterMethod
	public void methodTearDown(ITestResult result) throws IOException {
		
		if(result.getStatus()==ITestResult.FAILURE) {
			test.log(Status.FAIL, "Failed Test Name - "+ result.getName());
			test.log(Status.FAIL, "Test Failure Message - " + result.getThrowable());
			
			String screenshotPath=screenshotMethod(driver, result.getName());
			test.addScreenCaptureFromPath(screenshotPath);
			
		}else if(result.getStatus()==ITestResult.SKIP) {
			test.log(Status.SKIP,"Skipped Test Name - " + result.getName());
			test.log(Status.SKIP, "Test Skip Message - " + result.getThrowable());
		}else if(result.getStatus()==ITestResult.SUCCESS) {
			test.log(Status.PASS,"Test Passed Name - " +result.getName());
		}
		
	}
	@AfterTest
	public void TearDown() {
		extent.flush();
		driver.quit();
		
	}

}
