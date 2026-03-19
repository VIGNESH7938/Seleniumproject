package com.object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPage {

	public CheckOutPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "BillingNewAddress_CountryId")
	private WebElement countryDropDown;
	
	@FindBy(id = "BillingNewAddress_City")
	private WebElement cityTextBox;
	
	@FindBy(id = "BillingNewAddress_Address1")
	private WebElement address1TextBox;
	
	@FindBy(id = "BillingNewAddress_Address2")
	private WebElement address2TextBox;
	
	@FindBy(id = "BillingNewAddress_ZipPostalCode")
	private WebElement zipPostalCodeTextBox;
	
	@FindBy(id = "BillingNewAddress_PhoneNumber")
	private WebElement phoneNumberTextBox;
	
	@FindBy(id = "BillingNewAddress_FaxNumber")
	private WebElement faxNumberTextBox;
	
	@FindBy(xpath  = "//input[@value='Continue' and @onclick='Billing.save()']")
	private WebElement billingAddressContinueButton;
	
	@FindBy(xpath = "//input[@value='Continue' and @onclick='Shipping.save()']")
	private WebElement shippingAddressContinueButton;
	
	@FindBy(xpath = "//input[@value='Continue' and @onclick='ShippingMethod.save()']")
	private WebElement shippingMethodContinueButton;
	
	@FindBy(xpath = "//input[@value='Continue' and @onclick='PaymentMethod.save()']")
	private WebElement paymentMethodContinueButton;
	
	@FindBy(xpath = "//input[@value='Continue' and @onclick='PaymentInfo.save()']")
	private WebElement paymentInformationContinueButton;
	
	@FindBy(xpath = "//input[@value='Confirm']")
	private WebElement confirmButton;
	
	@FindBy(xpath = "//ul[@class='details']/descendant::li[contains(text(),'Order number')]")
	private WebElement orderNumber;
	
	@FindBy(xpath = "//input[@value='Continue']")
	private WebElement continueButton;

	public WebElement getCountryDropDown() {
		return countryDropDown;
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

	public WebElement getBillingAddressContinueButton() {
		return billingAddressContinueButton;
	}

	public WebElement getShippingAddressContinueButton() {
		return shippingAddressContinueButton;
	}

	public WebElement getShippingMethodContinueButton() {
		return shippingMethodContinueButton;
	}

	public WebElement getPaymentMethodContinueButton() {
		return paymentMethodContinueButton;
	}

	public WebElement getPaymentInformationContinueButton() {
		return paymentInformationContinueButton;
	}

	public WebElement getConfirmButton() {
		return confirmButton;
	}

	public WebElement getOrderNumber() {
		return orderNumber;
	}

	public WebElement getContinueButton() {
		return continueButton;
	}
	
	
	
	
	
	
}
