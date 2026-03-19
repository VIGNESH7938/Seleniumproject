package com.demo_Web_Shop;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.generic_Utilities.Base_Test;
import com.generic_Utilities.File_Utility;
import com.generic_Utilities.WebDriver_Utility;
import com.object_Repository.CartPage;
import com.object_Repository.CheckOutPage;
import com.object_Repository.HomePage;

public class PurchaseTest extends Base_Test {

	
	@Test
	public void purchaseTest()
	{
		HomePage hp=new HomePage(driver);
		hp.getSearchBoxTextBox().sendKeys("Computing and Internet");
		hp.getSearchButton().click();
		
		driver.findElement(By.xpath("//a[text()='Computing and Internet']/../..//input[@value='Add to cart']")).click();
		test.log(Status.INFO, "Product has been added to the cart successfully...!");
		
		driver.findElement(By.xpath("//span[@class='close']")).click();
		
		WebDriver_Utility.scrollToWebElement(hp.getShoppingCartLink(), driver, true);
		
		hp.getShoppingCartLink().click();
		
		Assert.assertEquals(driver.findElement(By.xpath("//a[text()='Computing and Internet' and @class='product-name']")).isDisplayed(),true,"Product has not been Added Successfully.....!");
		
		CartPage cp=new CartPage(driver);
		cp.getTermsOfServiceCheckBox().click();
		cp.getCheckOutButton().click();
		
		CheckOutPage cop=new CheckOutPage(driver);
		
		Select select=new Select(cop.getCountryDropDown());
		select.selectByVisibleText(File_Utility.getSingleStringDataFromExcel("AddressSheet", 1, 3));
		
		cop.getCityTextBox().sendKeys(File_Utility.getSingleStringDataFromExcel("AddressSheet", 1, 4));
		cop.getAddress1TextBox().sendKeys(File_Utility.getSingleStringDataFromExcel("AddressSheet", 1, 5));
		cop.getAddress2TextBox().sendKeys(File_Utility.getSingleStringDataFromExcel("AddressSheet", 1, 6));
		cop.getZipPostalCodeTextBox().sendKeys(File_Utility.getSingleIntDataFromExcel("AddressSheet", 1, 7));
		cop.getPhoneNumberTextBox().sendKeys(File_Utility.getSingleIntDataFromExcel("AddressSheet", 1, 8));
		test.log(Status.INFO, "Address has been added successfully...!");
		
		cop.getBillingAddressContinueButton().click();
		cop.getShippingAddressContinueButton().click();
		cop.getShippingMethodContinueButton().click();
		cop.getPaymentMethodContinueButton().click();
		cop.getPaymentInformationContinueButton().click();
		
		WebDriver_Utility.scrollToWebElement(cop.getConfirmButton(), driver, true);
		
		cop.getConfirmButton().click();
		
		Reporter.log(cop.getOrderNumber().getText());
		test.log(Status.INFO,"Product Order Number :  "+cop.getOrderNumber().getText());
		cop.getContinueButton().click();
		test.log(Status.PASS, "Product has been purchased successfully...!");
		
	}
	
}
