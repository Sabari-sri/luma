package com.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;

public class CheckOutPage extends BaseClass {
	public CheckOutPage()
	{
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//span[text()='Place Order']")
	private WebElement placeOrder;
	
	@FindBy(xpath="//span[text()='Next']")
	private WebElement next;
	
	@FindBy(name="telephone")
	private WebElement mobile;
	
	@FindBy(name="postcode")
	private WebElement zipCode;
	
	@FindBy(name="region_id")
	private WebElement state;
	
	@FindBy(name="country_id")
	private WebElement country;
	
	@FindBy(name="firstname")
	private WebElement customerFirstName;
	
	@FindBy(name="lastname")
	private WebElement customerLastName;
	
	@FindBy(name="company")
	private WebElement company;
	
	@FindBy(name="street[0]")
	private WebElement street;
	
	@FindBy(name="city")
	private WebElement city;
	
	public WebElement getPlaceOrder() {
		return placeOrder;
	}

	public WebElement getNext() {
		return next;
	}

	public WebElement getMobile() {
		return mobile;
	}

	public WebElement getZipCode() {
		return zipCode;
	}

	public WebElement getState() {
		return state;
	}

	public WebElement getCountry() {
		return country;
	}

	public WebElement getCustomerFirstName() {
		return customerFirstName;
	}

	public WebElement getCustomerLastName() {
		return customerLastName;
	}

	public WebElement getCompany() {
		return company;
	}

	public WebElement getStreet() {
		return street;
	}

	public WebElement getCity() {
		return city;
	}

	@FindBy(xpath="(//input[@id='customer-email'])[1]")
	private WebElement customerEmail;
	
	public WebElement getCustomerEmail() {
		return customerEmail;
	}
}
