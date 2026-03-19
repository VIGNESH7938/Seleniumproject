package com.object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@class='header-links']/descendant::a[@class='account']")
	private WebElement userNameLink;
	
	@FindBy(linkText = "Log out")
	private WebElement logoutLink;
	
	@FindBy(xpath = "//a[@class='ico-cart']/descendant::span[text()='Shopping cart']")
	private WebElement shoppingCartLink;
	
	@FindBy(xpath = "//a[@class='ico-wishlist']/descendant::span[text()='Wishlist']")
	private WebElement wishlistButton;
	
	@FindBy(xpath = "//a[text()='$25 Virtual Gift Card']/../..//input[@value='Add to cart']")
	private WebElement giftCardAddToCartButton;
	
	@FindBy(xpath = "//a[text()='14.1-inch Laptop']/../..//input[@value='Add to cart']")
	private WebElement laptop14InchAddToCartButton;
	
	@FindBy(id = "small-searchterms")
	private WebElement searchBoxTextBox;
	
	@FindBy(xpath = "//input[@value='Search']")
	private WebElement searchButton;
	

	
	public WebElement getUserNameLink() {
		return userNameLink;
	}


	public WebElement getLogoutLink() {
		return logoutLink;
	}


	public WebElement getShoppingCartLink() {
		return shoppingCartLink;
	}


	public WebElement getWishlistButton() {
		return wishlistButton;
	}


	public WebElement getGiftCardAddToCartButton() {
		return giftCardAddToCartButton;
	}


	public WebElement getLaptop14InchAddToCartButton() {
		return laptop14InchAddToCartButton;
	}


	public WebElement getSearchBoxTextBox() {
		return searchBoxTextBox;
	}


	public WebElement getSearchButton() {
		return searchButton;
	}



	
	
	
	



}

