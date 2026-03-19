package com.generic_Utilities;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listener_Implementation_Class implements ITestListener{
	
	
	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		
		TakesScreenshot ts=(TakesScreenshot) Base_Test.sdriver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File destination=new File("./screenshots/DWS_"+Java_Utility.getCurrentDateAndTime()+".jpeg");
		
		try {
			FileHandler.copy(source, destination);
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

}
