package com.generic_Utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

public class WebDriver_Utility {
	
	public static void getScreenshotOfWebpage(WebDriver driver)
	{
		TakesScreenshot ts=(TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File destination=new File("./screenshots/DWS_"+Java_Utility.getCurrentDateAndTime()+".jpeg");
		try {
			FileHandler.copy(source, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void getScreenshotOfWebElement(WebElement element)
	{
		File source = element.getScreenshotAs(OutputType.FILE);
		File destination=new File("./screenshots/DWS_"+Java_Utility.getCurrentDateAndTime()+".jpeg");
		try {
			FileHandler.copy(source, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void scrollToWebElement(WebElement element,WebDriver driver,boolean b)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView("+b+")", element);
	}

}
