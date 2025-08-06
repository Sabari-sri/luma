package com.base;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class BaseClass {
	public static WebDriver driver;
	
	public static void launchingBrowser(String browser) {
		
		if (browser.equalsIgnoreCase("chrome")) {
			driver= new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge"))
		{
			driver= new EdgeDriver();
		}		
	}
	public static void launchingUrl(String url) {
		driver.get(url);
	}
	
	public static void windowMaximize() {
		
		driver.manage().window().maximize();
	}
	
    public static void windowMinimize() {
		
		driver.manage().window().minimize();
	}
	public static void back() {
		
		driver.navigate().back();
	}
	public static void forward() 
	{
		driver.navigate().forward();
	}
	public static void refresh() {
		
		driver.navigate().refresh();
	}
	public static void navigteTo(String url) {
		
		driver.navigate().to(url);
	}
    public static void Quit() {
		
		driver.quit();
	}	
    public static void clicking(WebElement element) {
		
	    element.click();
	}
    public static void inputingValues(WebElement element,String value) {
		
	    element.sendKeys(value);
	}
    public static void implicitlyWait(int sec) {
		
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
	}
    public static void takeWindowScreenShot(String name) throws IOException
    {
    	TakesScreenshot screenshot =(TakesScreenshot)driver;
		File source = screenshot.getScreenshotAs(OutputType.FILE);
		File destination = new File("D:\\selenium screen shot\\"+name+".PNG");
		FileHandler.copy(source, destination);
    }
    public static void clearValues(WebElement element)
    {
    	element.clear();
    }
    public static void selectByText(WebElement element,String value)
    {
    	Select sort = new Select(element);
		sort.selectByVisibleText(value);
    }
    public static JavascriptExecutor javaScriptObject()
    {
    	JavascriptExecutor js =(JavascriptExecutor) driver;
    	return js;
    }
    public static void scrollDown(int value)
    {
    	javaScriptObject().executeScript("window.scrollBy(0,"+value+");");
    }
    public static void scrollUp(int value)
    {
    	javaScriptObject().executeScript("window.scrollBy(0,-"+value+");");
    }
    public static void scrollIntoView(WebElement element)
    {
    	javaScriptObject().executeScript("arguments[0].scrollIntoView();",element);
    }
    public static void jsClick(WebElement element )
    {
    	javaScriptObject().executeScript("arguments[0].click();",element);
    }
    public static void jsInputingValues(WebElement element)
    {
    	javaScriptObject().executeScript("arguments[0].click();",element);
    }
    public static void scrollTop()
    {
    	javaScriptObject().executeScript("window.scrollBy(0,0);");
    }
    public static void scrollBottom()
    {
    	javaScriptObject().executeScript("window.scrollBy(0,document.body.scrollHeight);");
    }
    public static Robot robo() throws AWTException
    {
    	Robot robo = new Robot();
    	return robo;
    }
    public static Actions action() throws AWTException
    {
    	Actions action = new Actions(driver);
    	return action;
    }
    public static void down() throws AWTException
    {
    	robo().keyPress(KeyEvent.VK_DOWN);
    }
    public static void enter() throws AWTException
    {
    	robo().keyPress(KeyEvent.VK_ENTER);
    }
    public static void rightclick(WebElement element) throws AWTException
    {
    	action().contextClick(element).perform();
    }
    public static List<String> windowHandleObject()
    {
    	Set<String>windowHandles=driver.getWindowHandles();
    	List<String>windowList=new ArrayList<String>(windowHandles);
    	return windowList;
    }
    public static void windowHandle(int tab) throws AWTException
    {
    	driver.switchTo().window(windowHandleObject().get(tab-1));
    }
    
}
