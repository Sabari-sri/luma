package com.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;

public class CartPage extends BaseClass{
	public CartPage()
	{
		PageFactory.initElements(driver,this);
	}

	@FindBy(xpath="(//input[@data-cart-item-id='MH07-M-Green'])[2]")
	private WebElement product1Edit;
	
	@FindBy(xpath="(//input[@data-cart-item-id='MH08-L-Red'])[2]")
	private WebElement product2Edit;

	@FindBy(xpath="(//button[@name='update_cart_action'])[2]")
	private WebElement updateCartdetail;

	@FindBy(xpath="(//button[@title='Proceed to Checkout'])[2]")
	private WebElement proceed;
	
	public WebElement getProduct1Edit() {
		return product1Edit;
	}

	public WebElement getProduct2Edit() {
		return product2Edit;
	}

	public WebElement getUpdateCartdetail() {
		return updateCartdetail;
	}

	public WebElement getProceed() {
		return proceed;
	}
}
