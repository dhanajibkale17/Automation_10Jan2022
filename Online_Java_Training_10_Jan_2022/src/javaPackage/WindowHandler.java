package javaPackage;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WindowHandler {

	@Test
	public void WindowHandler1() throws Exception {

		System.setProperty("webdriver.chrome.driver","F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(); 
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);		
		driver.get("https://www.myntra.com/men-casual-shoes");	    
		driver.manage().window().maximize();

		String title = driver.getTitle();
		System.out.println(title);
		driver.findElement(By.xpath("//img[@title='U.S. Polo Assn. Men White Clarkin Sneakers']")).click();		

		Set<String> handle = driver.getWindowHandles();
		Iterator<String> it = handle.iterator();
		String parentwindowid = it.next();
		System.out.println("your Parent window id is: " + parentwindowid);
		String childwindowid = it.next();
		System.out.println("your child window id is: " + childwindowid);				

		driver.switchTo().window(childwindowid);
		String title1 = driver.getTitle();
		System.out.println(title1);
		Assert.assertEquals("Buy U.S. Polo Assn. Men White Clarkin Sneakers - Casual Shoes for Men 10339033 | Myntra", title1);
		System.out.println("Asseration U.S. Polo Sucessfully.");		
		driver.close();		
		//switch to the parent window			
		driver.switchTo().window(parentwindowid);	
		String title3 = driver.getTitle();
		System.out.println(title3);				
	}	
}
