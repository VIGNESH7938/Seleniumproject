package com.demo_Web_Shop;

import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.generic_Utilities.Base_Test;
import com.generic_Utilities.File_Utility;
import com.object_Repository.AddressAddPage;
import com.object_Repository.AddressesPage;
import com.object_Repository.HomePage;
import com.object_Repository.MyAccountPage;

public class AddressTest extends Base_Test {

	@Test(priority = 1,groups = "smokeTesting")
	public void addAddressTest()
	{
		
		HomePage hp=new HomePage(driver);
		hp.getUserNameLink().click();
		
		MyAccountPage ac=new MyAccountPage(driver);
		ac.getAddressesLink().click();
		
		AddressesPage ap=new AddressesPage(driver);
		ap.getAddNewButton().click();
		
		AddressAddPage aap=new AddressAddPage(driver);
		aap.getFirstNameTextBox().sendKeys(File_Utility.getSingleStringDataFromExcel("AddressSheet", 1, 0));
		aap.getLastNameTextBox().sendKeys(File_Utility.getSingleStringDataFromExcel("AddressSheet", 1, 1));
		aap.getEmailTextBox().sendKeys(File_Utility.getSingleStringDataFromExcel("AddressSheet", 1, 2));
		Select select=new Select(aap.getCountryDropDown());
		select.selectByVisibleText(File_Utility.getSingleStringDataFromExcel("AddressSheet", 1, 3));
		aap.getCityTextBox().sendKeys(File_Utility.getSingleStringDataFromExcel("AddressSheet", 1, 4));
		aap.getAddress1TextBox().sendKeys(File_Utility.getSingleStringDataFromExcel("AddressSheet", 1, 5));
		aap.getAddress2TextBox().sendKeys(File_Utility.getSingleStringDataFromExcel("AddressSheet", 1, 6));
		aap.getZipPostalCodeTextBox().sendKeys(File_Utility.getSingleIntDataFromExcel("AddressSheet", 1, 7));
		aap.getPhoneNumberTextBox().sendKeys(File_Utility.getSingleIntDataFromExcel("AddressSheet", 1, 8));
		aap.getSaveButton().click();
		test.log(Status.PASS, "Address has been added sucessfully...!");
	}
	
	@Test(priority = 2,groups ="smokeTesting")
	public void editAddressTest()
	{
		
		HomePage hp=new HomePage(driver);
		hp.getUserNameLink().click();
		
		MyAccountPage ac=new MyAccountPage(driver);
		ac.getAddressesLink().click();
		
		AddressesPage ap=new AddressesPage(driver);
		ap.getEditButton().click();
		
		AddressAddPage aap=new AddressAddPage(driver);
		aap.getLastNameTextBox().clear();
		aap.getLastNameTextBox().sendKeys("Dass");
		aap.getSaveButton().click();
		test.log(Status.PASS, "Address has been edited successfully...!");
		
	}
	
	
	
	@Test(priority = 3,groups = "smokeTesting")
	public void deleteAddressTest()
	{
		
		HomePage hp=new HomePage(driver);
		hp.getUserNameLink().click();
		
		MyAccountPage ac=new MyAccountPage(driver);
		ac.getAddressesLink().click();
		
		AddressesPage ap=new AddressesPage(driver);
		ap.getDeleteButton().click();
		
		driver.switchTo().alert().accept();
		
		driver.navigate().refresh();
		test.log(Status.PASS, "Address has been deleted successfully");
//		ap.getDeleteButton().click();
//		
//		driver.switchTo().alert().accept();
//		
//		ap.getDeleteButton().click();
//		
//		driver.switchTo().alert().accept();)
		
	}
	
	
}
