package com.object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

	public CartPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//input[@name='updatecart']")
	private WebElement updateShoppingCartButton;
	
	@FindBy(xpath = "//input[@name='continueshopping']")
	private WebElement contineShoppingButton;
	
	@FindBy(id = "termsofservice")
	private WebElement termsOfServiceCheckBox;
	
	@FindBy(id = "checkout")
	private WebElement checkOutButton;
	
	

	public WebElement getUpdateShoppingCartButton() {
		return updateShoppingCartButton;
	}

	public WebElement getContineShoppingButton() {
		return contineShoppingButton;
	}

	public WebElement getTermsOfServiceCheckBox() {
		return termsOfServiceCheckBox;
	}

	public WebElement getCheckOutButton() {
		return checkOutButton;
	}
	
	
	
	
}
