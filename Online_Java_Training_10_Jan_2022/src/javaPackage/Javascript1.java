package javaPackage;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Javascript1 {

	public static void main(String[] args) throws InterruptedException {

		// Setting the property of chrome browser and passing chromedriver path
		//System.setProperty("webdriver.chrome.driver", "D:\\Data\\javaWorkspace\\chromedriver.exe");
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(); // Launching Browser Instance
		driver.manage().window().maximize(); // Maximize the Window
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.manage().deleteAllCookies(); // Delete All Cookies
		driver.get("https://www.facebook.com/"); // Open URL

		// Introducing JavascriptExecutor interface and cast the interfaces
		JavascriptExecutor jse = (JavascriptExecutor) driver;

		// Locate Web Element using JavascriptExecutor
		jse.executeScript("document.getElementById('email').value='abc@gmail.com'");
		jse.executeScript("document.getElementById('pass').value='12345'");
		
		//Click method
		//WebDriver element= (WebDriver) driver.findElement(By.name("login"));
		//jse.executeScript("arguments[0].click();", element);
		

		// Scroll Down using Javascript
		Thread.sleep(3000);
		jse.executeScript("window.scrollBy(0, 400)");

		// Scroll Up using Javascript
		Thread.sleep(3000);
		jse.executeScript("window.scrollBy(0, -400)");
		
		//Get Title		
		Thread.sleep(3000);
		String sText =  jse.executeScript("return document.title;").toString();
		System.out.println("Web Page Title:- "+sText);
	    String sText1 = jse.executeScript("return document.documentElement.innerText;").toString();
	    System.out.println("Web Page innerText:- "+sText1);
	    
	     	    
	    //Size of Windows
	    //Thread.sleep(3000);	
	    //jse.executeScript("return window.innerHeight;");
	    //jse.executeScript("return window.innerWidth;");
	    
	    //Total Frame in Web Page
	    //Thread.sleep(3000);	
	    //jse.executeScript("document.frames.length;");
	    //System.out.println(jse);
	    
	  //Nevigate Other WebPage
	    Thread.sleep(3000);	    
	    jse.executeScript("window.location = 'https://yahoo.com'");
		
		

	}

}
