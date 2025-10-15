package javaPackage;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actions_MouseSimulation2_dragAndDrop{

	public static void main(String[] args) throws InterruptedException {

		// Setting the property of chrome browser and passing chromedriver path
		System.setProperty("webdriver.chrome.driver", "D:\\Data\\javaWorkspace\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(); // Launching Browser Instance
		driver.manage().window().maximize(); // Maximize the Window
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get("https://jqueryui.com/droppable/"); // Open URL

		// Switching Frame
		List<WebElement> allFrames = driver.findElements(By.tagName("iframe"));
		System.out.println("Total Frames :- " + allFrames.size());

		for (int i = 0; i < allFrames.size(); i++) {
			driver.switchTo().frame(i); // Switching inside frame
			if (driver.findElement(By.id("draggable")).isDisplayed()
					&& driver.findElement(By.id("droppable")).isDisplayed()) {
				Thread.sleep(2000);
				Actions act = new Actions(driver);
				act.dragAndDrop(driver.findElement(By.id("draggable")), driver.findElement(By.id("droppable"))).build()
						.perform();
				System.out.println("Element found in " + (i + 1) + " frame");
			}
		}

	}

}
