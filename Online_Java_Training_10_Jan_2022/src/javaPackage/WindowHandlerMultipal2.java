package javaPackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowHandlerMultipal2 {
	static WebDriver driver;

	public static void main(String[] args) 
	{
  
		WebDriverManager.chromedriver().setup();
		//System.setProperty("webdriver.chrome.driver","F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\drivers\\chromedriver.exe");
		driver = new ChromeDriver(); 
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);		
		driver.get("https://opensource-demo.orangehrmlive.com/");	   //parent Window 
		String parentWindowId = driver.getWindowHandle();
		driver.manage().window().maximize();

		driver.findElement(By.xpath("//img[@alt='LinkedIn OrangeHRM group']")).click();
		driver.findElement(By.xpath("//img[@alt='OrangeHRM on Facebook']")).click();
		driver.findElement(By.xpath("//img[@alt='OrangeHRM on twitter']")).click();
		driver.findElement(By.xpath("//img[@alt='OrangeHRM on youtube']")).click();

		Set<String>handles = driver.getWindowHandles();
		List<String>hList = new ArrayList<String>(handles);
		if(switchToRightWindow("twitter",hList)) 
		{
			System.out.println(driver.getCurrentUrl() +": "+ driver.getTitle());			
		}
		closeAllWindow(hList,parentWindowId);
		switchToParentWindow(parentWindowId);
		System.out.println(driver.getCurrentUrl() +": "+ driver.getTitle());	
	}
	
	
	public static void closeAllWindow(List<String>hList,String parentWindowId){
		for(String e : hList) {
			if(!e.equals(parentWindowId)) {
				driver.switchTo().window(e).close();
			}
		}
		
	}
	
	public static void switchToParentWindow(String parentWindowId) {
		driver.switchTo().window(parentWindowId);
	}


	public static boolean switchToRightWindow(String windowTitle,List<String> hList) 
	{

		for(String e:hList) 
		{
			String title = driver.switchTo().window(e).getTitle();
			if(title.contains(windowTitle)) {
				System.out.println("Found the Right Window....");
				return true;
				}
			//System.out.println("Title: "+title);
		}
		return false;
	}
}
	


