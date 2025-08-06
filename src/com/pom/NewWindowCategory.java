package com.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;

public class NewWindowCategory extends BaseClass {
		public NewWindowCategory()
		{
			PageFactory.initElements(driver,this);
		}

	@FindBy(xpath="//div[@id='option-label-size-143-item-168']")
	private WebElement size;
	
	@FindBy(id="option-label-color-93-item-53")
	private WebElement color;
	
	@FindBy(xpath="//input[@class='input-text qty']")
	private WebElement qty;
	
	@FindBy(id="product-addtocart-button")
	private WebElement addCart;
	
	public WebElement getSize() {
		return size;
	}

	public WebElement getColor() {
		return color;
	}

	public WebElement getQty() {
		return qty;
	}

	public WebElement getAddCart() {
		return addCart;
	}

	//switch previous winndow code here
}
