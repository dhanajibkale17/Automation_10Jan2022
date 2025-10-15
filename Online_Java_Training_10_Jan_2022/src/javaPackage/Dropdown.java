package javaPackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) throws InterruptedException {

		// Setting the property of chrome browser and passing chromedriver path
		System.setProperty("webdriver.chrome.driver",
				"F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//*[@data-testid='open-registration-form-button']")).click();
		Thread.sleep(3000);

		// 1st way - Not recommended but industry mostly use
		List<WebElement> birthMonth = driver.findElements(By.xpath("//select[@id='month']/option"));
		System.out.println("Total dropdown values :- " + birthMonth.size());
		System.out.println(birthMonth.get(8).isEnabled()); // True
		birthMonth.get(8).click(); // September

		// 2nd Way - Recommended
		WebElement bm = driver.findElement(By.xpath("//select[@id='month']"));
		Select month = new Select(bm); // Select Class Parameterized Constructor
		month.selectByVisibleText("Apr"); // Select by visible text - Apr
		month.selectByValue("12"); // Select by value - Dec
		month.selectByIndex(10); // Select by index - Nov
		System.out.println(month.getFirstSelectedOption().getText()); // Get Current Selected value - Nov

		// 3rd Way - Will store all dropdown values in a list
		List<WebElement> dropdown = month.getOptions();
		System.out.println("Total Dropdown values :- " + dropdown.size());
		for (int i = 0; i < dropdown.size(); i++) {
			String dropdownValues = dropdown.get(i).getText();
			if (dropdownValues.equalsIgnoreCase("Aug")) {
				dropdown.get(i).click();
			}
		}

		// 4th Way - Check if the dropdown support multi selection
		System.out.println(month.isMultiple()); // false
		month.selectByVisibleText("Dec"); // Select by visible text - Dec
		month.selectByValue("10"); // Select by value - Oct
		month.selectByIndex(10); // Select by index - Nov

		// Deselect the selected dropdown value
		month.deselectByVisibleText("Dec"); // Select by visible text - Dec
		month.deselectByValue("10"); // Select by value - Oct
		month.deselectByIndex(10); // Select by index - Nov
		month.deselectAll(); // Deselect all selected values

		// 5th Way
		bm.sendKeys("Feb");

		// 6th Way
		Thread.sleep(3000);
		driver.findElement(By.xpath("//select[@id='month']")).sendKeys("Mar");

	}

}
