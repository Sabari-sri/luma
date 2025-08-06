package com.runner;
import java.awt.AWTException;
import java.io.IOException;
import com.base.BaseClass;
import com.pom.AccountCreating;
import com.pom.CartPage;
import com.pom.CheckOutPage;
import com.pom.LumaHomePage;
import com.pom.NewWindowCategory;

public class RunnerClass extends BaseClass
{
	public static void main(String[] args) throws InterruptedException, AWTException, IOException 
	{
		launchingBrowser("chrome");
		launchingUrl("https://magento.softwaretestingboard.com/");
		windowMaximize();
		implicitlyWait(10);
		LumaHomePage homepage =new LumaHomePage();
		clicking(homepage.getCreateAccount());
		Thread.sleep(5000);
		AccountCreating login = new AccountCreating();
		inputingValues(login.getFirstName(),"Saba");
		inputingValues(login.getLastName(),"K");
		inputingValues(login.getEmail(),"kkkkkk@gmail.com");
		inputingValues(login.getPassword(),"paswor@123");
		inputingValues(login.getConfirmPassword(),"paswor@123");
		clicking(login.getSubmit());
		clicking(homepage.getMen());
		clicking(homepage.getHoodiesSweatshirts());
		clicking(homepage.getSortBy());
		selectByText(homepage.getSortBy(),"Price");
		scrollDown(300);
		Thread.sleep(3000);
		clicking(homepage.getMeterial());
		clicking(homepage.getHemp());
		rightclick(homepage.getProduct());
		Thread.sleep(3000);
		down();
		enter();
		Thread.sleep(3000);
		windowHandle(2);
//		clicking(homepage.getProduct()); // mouse over new window frame
		scrollDown(300);
		NewWindowCategory newwindow = new NewWindowCategory();
		clicking(newwindow.getSize());
		clicking(newwindow.getColor());
		clearValues(newwindow.getQty());
		inputingValues(newwindow.getQty(),"4");
		clicking(newwindow.getAddCart());
		windowHandle(1);
//		back(); // back to previous window frame 
		clicking(homepage.getClearAll());
		clicking(homepage.getProduct2());
		scrollDown(300);
		Thread.sleep(2000);
		clicking(homepage.getSize2());
		clicking(homepage.getColor2());
		clicking(homepage.getAddCart2());
		Thread.sleep(3000);
		scrollTop();
		clicking(homepage.getMainCart());
		scrollDown(150);
		clicking(homepage.getViewEdit());
		CartPage cartpage = new CartPage();
		clearValues(cartpage.getProduct1Edit());
		inputingValues(cartpage.getProduct1Edit(),"2");
		clearValues(cartpage.getProduct2Edit());
		inputingValues(cartpage.getProduct2Edit(),"2");
		scrollDown(2000);
		clicking(cartpage.getUpdateCartdetail());
		Thread.sleep(5000);
		jsClick(cartpage.getProceed());
		Thread.sleep(5000);
		CheckOutPage checkout = new CheckOutPage();
		inputingValues(checkout.getCompany(),"green");
		inputingValues(checkout.getStreet(),"thanjore");
		inputingValues(checkout.getCity(),"thanjore");
		scrollDown(2000);
		selectByText(checkout.getCountry(),"India");
		Thread.sleep(4000);
		selectByText(checkout.getState(),"Tamil Nadu");
		inputingValues(checkout.getZipCode(),"614601");		
		inputingValues(checkout.getMobile(),"1234567800");
		scrollBottom();
		clicking(checkout.getNext());
		Thread.sleep(2000);
		scrollBottom();
		jsClick(checkout.getPlaceOrder());
		Thread.sleep(1000);
		takeWindowScreenShot("luma");
	}
}
