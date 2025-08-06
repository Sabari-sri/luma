package com.testNG;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.Parameters;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.base.BaseClass;
import com.pom.AccountCreating;
import com.pom.CartPage;
import com.pom.CheckOutPage;
import com.pom.LumaHomePage;
import com.pom.NewWindowCategory;

public class LumaTestng extends BaseClass
{	
		LumaHomePage homepage;
		@BeforeSuite
		public void beforeSuite()
		{
			System.out.println("like database connection");
		}
		@Parameters("browser")
		@BeforeTest
		public void beforeTest(String browser)
		{
		launchingBrowser(browser);
		}
		@Parameters("url")
		@BeforeClass
		public void beforeClass(String url) {
		launchingUrl(url);
		windowMaximize();
		implicitlyWait(10);
		}
		@BeforeMethod
		public void beforeMethod()
		{
			System.out.println("write navigations ");
		}
		@Test 
		public void homePage() throws InterruptedException
		{
		homepage =new LumaHomePage();
		clicking(homepage.getCreateAccount());
		Thread.sleep(5000);
		}
		@Parameters ({"firstName","lastName","gmail","password","confirmPassword"})
		@Test(priority = 1)
		public void logInPage(String firstName , String lastName,String email,String password,String confirmPassword)
		{
		AccountCreating login = new AccountCreating();
		inputingValues(login.getFirstName(),firstName);
		inputingValues(login.getLastName(),lastName);
		inputingValues(login.getEmail(),email);
		inputingValues(login.getPassword(),password);
		inputingValues(login.getConfirmPassword(),confirmPassword);
		clicking(login.getSubmit());
		}
		@Parameters("sortBy")
		@Test(priority = 2) 
		public void homePage1(String sortBy) throws Exception 
		{
		clicking(homepage.getMen());
		clicking(homepage.getHoodiesSweatshirts());
		clicking(homepage.getSortBy());
		selectByText(homepage.getSortBy(),sortBy);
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
		}
		@Parameters("qty")
		@Test(dependsOnMethods = "homePage1")
		public void newWindow(String qty) throws Exception {
		scrollDown(300);
		NewWindowCategory newwindow = new NewWindowCategory();
		clicking(newwindow.getSize());
		clicking(newwindow.getColor());
		clearValues(newwindow.getQty());
		inputingValues(newwindow.getQty(),qty);
		clicking(newwindow.getAddCart());
		windowHandle(1);
		} 
		@Test(dependsOnMethods = "newWindow")
		public void homepage2() throws Exception
		{
		clicking(homepage.getClearAll());
		clicking(homepage.getProduct2());
		scrollDown(400);
		Thread.sleep(2000);
		clicking(homepage.getSize2());
		clicking(homepage.getColor2());
		clicking(homepage.getAddCart2());
		Thread.sleep(3000);
		scrollTop();
		clicking(homepage.getMainCart());
		scrollDown(150);
		clicking(homepage.getViewEdit());
		}
		@Parameters({"qty1","qty2"})
		@Test(dependsOnMethods = "homepage2")
		public void cartPage(String qty1,String qty2) throws Exception
		{
		CartPage cartpage = new CartPage();
		clearValues(cartpage.getProduct1Edit());
		inputingValues(cartpage.getProduct1Edit(),qty1); //2
		clearValues(cartpage.getProduct2Edit());
		inputingValues(cartpage.getProduct2Edit(),qty2); //2
		scrollDown(2000);
		clicking(cartpage.getUpdateCartdetail());
		Thread.sleep(5000);
		jsClick(cartpage.getProceed());
		Thread.sleep(5000);
		}
		@Parameters({"company","street","city","country","state","zipcode","mobile","fileName"})
		@Test(priority = 6)
		public void checkOut(String company,String street,String city,String country,String state,String zipcode,String mobile,String fileName) throws Exception
		{
		CheckOutPage checkout = new CheckOutPage();
		inputingValues(checkout.getCompany(),company); 
		inputingValues(checkout.getStreet(),street);
		inputingValues(checkout.getCity(),city);
		scrollDown(2000);
		selectByText(checkout.getCountry(),country);
		Thread.sleep(4000);
		selectByText(checkout.getState(),state);
		inputingValues(checkout.getZipCode(),zipcode);		
		inputingValues(checkout.getMobile(),mobile);
		scrollBottom();
		clicking(checkout.getNext());
		Thread.sleep(2000);
		scrollBottom();
		jsClick(checkout.getPlaceOrder());
		Thread.sleep(2000);
		takeWindowScreenShot(fileName);
		}
		@AfterMethod
		public void afterMethod (){
			System.out.println("Switching to the new window");
		}
		@AfterClass
		public void afterClas (){
			System.out.println("clear cookies");
		}
		@AfterTest
		public void afterTest (){
			System.out.println("terminate the browser");
			//Quit();
		}
		@AfterSuite
		public void afterSuite (){
			System.out.println("like terminate the database connection ");
		}
}
