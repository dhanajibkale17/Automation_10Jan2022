package javaPackage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.List;

public class Checkbox_Handler {

    public static void main(String[] args) {
    	
    	WebDriverManager.chromedriver().setup();
        // Set up the ChromeDriver driver
        WebDriver driver = new ChromeDriver();

        // Navigate to the app URL
        driver.get("http://demo.guru99.com/test/radio.html");

        // Find all checkboxes
        List<WebElement> checkBoxes = driver.findElements(By.xpath("//input[@type='checkbox']"));          

        // Print the total number of checkboxes
        System.out.println("Total number of checkboxes: " + checkBoxes.size());

        // Iterate through the checkboxes
        for (int i = 0; i < checkBoxes.size(); i++) {
        	
            WebElement checkbox = checkBoxes.get(i);

            // Check if the checkbox is enabled
            if (checkbox.isEnabled()) {
                // Check if the checkbox is already selected
                if (!checkbox.isSelected()) {
                    // Select the checkbox if it's not already selected
                    checkbox.click();
                    System.out.println("Checkbox " + i + " is selected");
                } else {
                    System.out.println("Checkbox " + i + " is already selected");
                }
            } else {
                System.out.println("Checkbox " + i + " is disabled");
            }
        }

        // Close the browser
        driver.close();
    }
}
