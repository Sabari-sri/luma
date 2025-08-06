package com.pom;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;

public class LumaHomePage extends BaseClass{
	public LumaHomePage() //constructor
	{
		PageFactory.initElements(driver,this); 
		//pageFactory intialize this driver to all elements
		//with constructor help
	}
	@FindBy(xpath="(//a[text()='Create an Account'])[1]")
	private WebElement createAccount;
	
	public WebElement getCreateAccount() {
		return createAccount;
	}
	
	@FindBy(xpath="(//span[text()='Men'])[1]")
	private WebElement men;
	
	@FindBy(xpath="//a[text()='Hoodies & Sweatshirts']")
	private WebElement hoodiesSweatshirts;
	
	@FindBy(id="sorter")
	private WebElement sortBy;
	
	@FindBy(xpath="(//div[@class='filter-options-title'])[6]")
	private WebElement meterial;
	
	@FindBy(xpath="//a[@href='https://magento.softwaretestingboard.com/men/tops-men/hoodies-and-sweatshirts-men.html?material=145&product_list_order=price']")
	private WebElement hemp;
	
	@FindBy(className="product-image-photo")
	private WebElement product;
	
	public WebElement getMen() {
		return men;
	}

	public WebElement getHoodiesSweatshirts() {
		return hoodiesSweatshirts;
	}

	public WebElement getSortBy() {
		return sortBy;
	}

	public WebElement getMeterial() {
		return meterial;
	}

	public WebElement getHemp() {
		return hemp;
	}

	public WebElement getProduct() {
		return product;
}

	@FindBy(xpath="//span[text()='Clear All']")
	private WebElement clearAll;
	
	@FindBy(xpath="//img[@src='https://magento.softwaretestingboard.com/pub/media/catalog/product/cache/7c4c1ed835fbbf2269f24539582c6d44/m/h/mh08-brown_main_1.jpg']")
	private WebElement product2;
	
	public WebElement getClearAll() {
		return clearAll;
	}

	public WebElement getProduct2() {
		return product2;
	}
	

	public WebElement getSize2() {
		return size2;
	}

	public WebElement getColor2() {
		return color2;
	}

	public WebElement getAddCart2() {
		return addCart2;
	}

	@FindBy(id="option-label-size-143-item-169")
	private WebElement size2;
	
	@FindBy(xpath="(//div[@class='swatch-option color'])[3]")
	private WebElement color2;
	
	@FindBy(id="product-addtocart-button")
	private WebElement addCart2;
	
	@FindBy(xpath="//a[@class='action showcart']")
	private WebElement mainCart;
	
	@FindBy(xpath="(//a[@href='https://magento.softwaretestingboard.com/checkout/cart/'])[2]")
	private WebElement viewEdit;
	
	
	public WebElement getMainCart() {
		return mainCart;
	}
	
	public WebElement getViewEdit() {
		return viewEdit;
	}
	
	
	//new tab code here
}

