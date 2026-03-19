package com.object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddressesPage {

	public AddressesPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath = "//input[@value='Add new']")
	private WebElement addNewButton;
	
	@FindBy(xpath = "//input[@value='Edit']")
	private WebElement editButton;
	
	@FindBy(xpath = "//input[@value='Delete']")
	private WebElement deleteButton;
	
	//strong[text()='asa sasas']/../..//input[@value='Edit']
	
	
	
	
	public WebElement getAddNewButton() {
		
		return addNewButton;
	}

	public WebElement getEditButton() {
		return editButton;
	}

	public WebElement getDeleteButton() {
		return deleteButton;
	}
	
	
	
	
}
