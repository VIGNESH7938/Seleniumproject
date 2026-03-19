package com.demo_Web_Shop;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.generic_Utilities.Base_Test;
import com.generic_Utilities.WebDriver_Utility;
import com.object_Repository.CartPage;
import com.object_Repository.HomePage;

public class ShoppingCartTest extends Base_Test {

	
	@Test(priority = 1)
	public void addingTheProductToTheCart()
	{
		
		HomePage hp=new HomePage(driver);
		hp.getSearchBoxTextBox().sendKeys("Computing and Internet");
		hp.getSearchButton().click();
		
		driver.findElement(By.xpath("//a[text()='Computing and Internet']/../..//input[@value='Add to cart']")).click();
		
		driver.findElement(By.xpath("//span[@class='close']")).click();
		
		WebDriver_Utility.scrollToWebElement(hp.getShoppingCartLink(), driver, true);
		
		hp.getShoppingCartLink().click();
		
		Assert.assertEquals(driver.findElement(By.xpath("//a[text()='Computing and Internet' and @class='product-name']")).isDisplayed(),true,"Product has not been Added Successfully.....!");
		Reporter.log("Product has been Added Successfully.....!");
		test.log(Status.PASS, "Product has been added to the cart successfully...!");
	}
	
	
	@Test(priority = 2)
	public void removingProductFromTheCart()
	{
		
		HomePage hp=new HomePage(driver);
		hp.getShoppingCartLink().click();
		
		driver.findElement(By.xpath("//a[text()='Computing and Internet' and @class='product-name']/../..//input[@name='removefromcart']")).click();
		
		CartPage cp=new CartPage(driver);
		cp.getUpdateShoppingCartButton().click();
		
		Assert.assertEquals(driver.findElement(By.xpath("//div[@class='order-summary-content']")).getText().contains("Your Shopping Cart is empty!"),true,"Product has not been Removed Successfully.....!");
		Reporter.log("Product has been Removed Successfully.....!");
		test.log(Status.PASS, "Product has been removed from the cart successfully...!");
		
	}
	
	
}
