package javaPackage;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actions_MouseSimulation3 {

	public static void main(String[] args) throws InterruptedException {

		// Setting the property of chrome browser and passing chromedriver path
		System.setProperty("webdriver.chrome.driver", "D:\\Data\\javaWorkspace\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(); // Launching Browser Instance
		driver.manage().window().maximize(); // Maximize the Window
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get("https://jqueryui.com/draggable/"); // Open URL

		// Switching Frame
		List<WebElement> allFrames = driver.findElements(By.tagName("iframe"));
		System.out.println("Total Frames :- " + allFrames.size());
		driver.switchTo().frame(0);

		// Will find draggable Web Element
		WebElement draggableElement = driver.findElement(By.id("draggable"));

		// Using Actions class, Drag the Web Element
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.dragAndDropBy(draggableElement, 30, 20).build().perform();

		// Drag the Web Element and click and hold using coordinates
		Thread.sleep(2000);
		act.clickAndHold(draggableElement).dragAndDropBy(draggableElement, 30, 30).build().perform();

	}

}
