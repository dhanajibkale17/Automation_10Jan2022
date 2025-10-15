package javaPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.List;

public class Dropdown_DynamicPaginationTableReader {
    public static void main(String[] args) throws InterruptedException {
        // Set path to ChromeDriver
        //System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Navigate to the website
            driver.get("https://practice.expandtesting.com/dynamic-pagination-table");
            Thread.sleep(2000); // wait for full page load

            // Locate dropdown
            Select dropdown = new Select(driver.findElement(By.name("example_length")));

            // Grab column headers
            List<WebElement> headers = driver.findElements(By.cssSelector("thead th"));
            int columnCount = headers.size();	
            String[] headerNames = new String[columnCount];
            for (int i = 0; i < columnCount; i++) {
                headerNames[i] = headers.get(i).getText();
            }

            // Dropdown values to test in sequence
            String[] dropdownOptions = {"3", "5", "10", "All"};

            for (String option : dropdownOptions) {
                System.out.println("===========================================");
                System.out.println("Selected dropdown value: " + option);
                System.out.println("-------------------------------------------");

                // Select value from dropdown
                dropdown.selectByVisibleText(option);
                Thread.sleep(2000); // wait for table to update

                // Get all visible rows
                List<WebElement> rows = driver.findElements(By.cssSelector("tbody tr"));
                System.out.println("Total Rows Displayed: " + rows.size());
                System.out.println();

                // Loop through each row
                int rowIndex = 1;
                for (WebElement row : rows) {
                    List<WebElement> cols = row.findElements(By.tagName("td"));
                    System.out.println("Row " + rowIndex + " (Total columns: " + cols.size() + "):");

                    for (int i = 0; i < cols.size(); i++) {
                        String header = i < headerNames.length ? headerNames[i] : "Column " + (i + 1);
                        System.out.println("   " + header + ": " + cols.get(i).getText());
                    }
                    System.out.println();
                    rowIndex++;
                }

                System.out.println("===========================================\n");
            }

        } finally {
            Thread.sleep(2000); // pause before closing
            driver.quit();
        }
    }
}
