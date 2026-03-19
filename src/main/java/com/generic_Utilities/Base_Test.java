package com.generic_Utilities;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.object_Repository.HomePage;
import com.object_Repository.LoginPage;
import com.object_Repository.WelcomePage;

public class Base_Test {

	public WebDriver driver;
	public static WebDriver sdriver;
	public ExtentReports report;
	public ExtentTest test; 
	@BeforeSuite(alwaysRun = true)
	public void configureReport()
	{
		ExtentSparkReporter spark=new ExtentSparkReporter("./src/test/resources/reports/DWS_Report_"+Java_Utility.getCurrentDateAndTime()+".html");
		spark.config().setTheme(Theme.DARK);
		spark.config().setDocumentTitle("DWS Report");
		
		report=new ExtentReports();
		report.attachReporter(spark);
		
	}
	
	@AfterSuite(alwaysRun = true)
	public void flushReport()
	{
		report.flush();
	}
	
	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void openBrowser(@Optional("chrome")String browser)
	{
		 if(browser.equals("chrome"))
			 {
			 	driver=new ChromeDriver();
			 }else if(browser.equals("edge"))
			 {
				 driver=new EdgeDriver();
			 }else if(browser.equals("firefox"))
			 {
				 driver=new FirefoxDriver();
			 }
		 sdriver=driver;
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		 driver.get(File_Utility.getPropertiesData("url"));
	}
	
	@AfterClass(alwaysRun = true)
	public void closeBrowser()
	{
		driver.quit();
	}
	
	@BeforeMethod(alwaysRun = true)
	public void loginToDWS(Method method) throws InterruptedException
	{
		test = report.createTest(method.getName());
		WelcomePage wp=new WelcomePage(driver);
		wp.getLoginLink().click();
		
		LoginPage lp=new LoginPage(driver);
		lp.getEmailTextBox().sendKeys(File_Utility.getPropertiesData("userName"));
		lp.getPasswordTextBox().sendKeys(File_Utility.getPropertiesData("passWord"));
		lp.getLoginButton().click();
		
	}
	
	@AfterMethod(alwaysRun = true)
	public void logoutFromDWS()
	{
		HomePage hp=new HomePage(driver);
		hp.getLogoutLink().click();
		
	}
	
}
