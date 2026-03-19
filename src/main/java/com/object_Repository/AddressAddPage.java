package com.object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddressAddPage {

	public AddressAddPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "Address_FirstName")
	private WebElement firstNameTextBox;
	
	@FindBy(id = "Address_LastName")
	private WebElement lastNameTextBox;
	
	@FindBy(id = "Address_Email")
	private WebElement emailTextBox;
	
	@FindBy(id = "Address_Company")
	private WebElement companyTextBox;
	
	@FindBy(id = "Address_CountryId")
	private WebElement countryDropDown;
	
	@FindBy(id = "Address_StateProvinceId")
	private WebElement stateDropDown;
	
	@FindBy(id = "Address_City")
	private WebElement cityTextBox;
	
	@FindBy(id = "Address_Address1")
	private WebElement address1TextBox;
	
	@FindBy(id = "Address_Address2")
	private WebElement address2TextBox;
	
	@FindBy(id = "Address_ZipPostalCode")
	private WebElement zipPostalCodeTextBox;
	
	@FindBy(id = "Address_PhoneNumber")
	private WebElement phoneNumberTextBox;
	
	@FindBy(id = "Address_FaxNumber")
	private WebElement faxNumberTextBox;
	
	@FindBy(xpath = "//input[@value='Save']")
	private WebElement saveButton;

	public WebElement getFirstNameTextBox() {
		return firstNameTextBox;
	}

	public WebElement getLastNameTextBox() {
		return lastNameTextBox;
	}

	public WebElement getEmailTextBox() {
		return emailTextBox;
	}

	public WebElement getCompanyTextBox() {
		return companyTextBox;
	}

	public WebElement getCountryDropDown() {
		return countryDropDown;
	}

	public WebElement getStateDropDown() {
		return stateDropDown;
	}

	public WebElement getCityTextBox() {
		return cityTextBox;
	}

	public WebElement getAddress1TextBox() {
		return address1TextBox;
	}

	public WebElement getAddress2TextBox() {
		return address2TextBox;
	}

	public WebElement getZipPostalCodeTextBox() {
		return zipPostalCodeTextBox;
	}

	public WebElement getPhoneNumberTextBox() {
		return phoneNumberTextBox;
	}

	public WebElement getFaxNumberTextBox() {
		return faxNumberTextBox;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}
	
	
	
	
	
	
	
	
}
