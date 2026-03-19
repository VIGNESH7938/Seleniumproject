package com.object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyAccountPage {

	public MyAccountPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[@class='listbox']/descendant::a[text()='Customer info']")
	private WebElement customerInfoLink;
	
	@FindBy(xpath = "//div[@class='listbox']/descendant::a[text()='Addresses']")
	private WebElement addressesLink;
	
	@FindBy(xpath = "//div[@class='listbox']/descendant::a[text()='Orders']")
	private WebElement ordersLink;
	
	@FindBy(xpath = "//div[@class='listbox']/descendant::a[text()='Downloadable products']")
	private WebElement downloadableProductsLink;
	
	@FindBy(xpath = "//div[@class='listbox']/descendant::a[text()='Back in stock subscriptions']")
	private WebElement backInStockLink;
	
	@FindBy(xpath = "//div[@class='listbox']/descendant::a[text()='Reward points']")
	private WebElement rewardPointsLink;
	
	@FindBy(xpath = "//div[@class='listbox']/descendant::a[text()='Change password']")
	private WebElement changePasswordLink;

	public WebElement getCustomerInfoLink() {
		return customerInfoLink;
	}

	public WebElement getAddressesLink() {
		return addressesLink;
	}

	public WebElement getOrdersLink() {
		return ordersLink;
	}

	public WebElement getDownloadableProductsLink() {
		return downloadableProductsLink;
	}

	public WebElement getBackInStockLink() {
		return backInStockLink;
	}

	public WebElement getRewardPointsLink() {
		return rewardPointsLink;
	}

	public WebElement getChangePasswordLink() {
		return changePasswordLink;
	}
	
	
	
	
	
}
