package javaPackage;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Popup_Handling {

	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();
		// Setting the property of chrome browser and passing chromedriver path
		//System.setProperty("webdriver.chrome.driver", "D:\\Data\\javaWorkspace\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(); // Launching Browser Instance
		driver.manage().window().maximize(); // Maximize the Window
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get("https://demoqa.com/browser-windows"); // Open URL

		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@id='windowButton']")).click();
		Thread.sleep(2000);

		// Print How many windows are opened
		Set<String> PopupID = driver.getWindowHandles();
		System.out.println(PopupID);
		System.out.println(PopupID.size());

		Iterator<String> abc = PopupID.iterator();
		String Window1 = abc.next();
		String Window2 = abc.next();

		// Print the title of Popup Window2 (Child Window)
		driver.switchTo().window(Window2);
		System.out.println(Window2); // alphanumeric id of Popup Window 2
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		driver.close(); // Will close current window

		// Print the title of Popup Window1 (Parent Window)
		driver.switchTo().window(Window1);
		System.out.println(Window1); // alphanumeric id of Popup Window 1
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		driver.quit(); // Will close current as well as all associated window
	}

}
