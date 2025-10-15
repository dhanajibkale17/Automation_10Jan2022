package SeleniumAssignment;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.List;

public class SLBSimpleJobSearch {
    public static void main(String[] args) {
        // Set up ChromeDriver (make sure chromedriver is in your system path)
    	WebDriverManager.chromedriver().setup();
    	WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // 1. Open SLB homepage
            driver.get("https://www.slb.com");
            Thread.sleep(3000); // simple wait for page to load

            // 2. Click on "Careers"
            WebElement careers = driver.findElement(By.xpath("//a[contains(text(),'Careers')]"));
            careers.click();
            Thread.sleep(3000); // wait for careers page

            // 3. Click on "Find a Job"
            WebElement findJob = driver.findElement(By.xpath("//a[contains(text(),'Find a Job')]"));
            findJob.click();
            Thread.sleep(5000); // wait for new page or tab to load

            // 4. Switch to new tab if opened
            for (String handle : driver.getWindowHandles()) {
                driver.switchTo().window(handle);
            }

            // 5. Find all job titles
            List<WebElement> jobs = driver.findElements(By.xpath("//a[contains(@class,'job-title')]"));

            // 6. Loop through jobs and click "CAM Field Specialists"
            boolean found = false;
            for (WebElement job : jobs) {
                String title = job.getText().trim();
                if (title.equalsIgnoreCase("CAM Field Specialists")) {
                    job.click();
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("CAM Field Specialists job not found.");
            } else {
                System.out.println("CAM Field Specialists job clicked.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                Thread.sleep(10000); // keep browser open for 10 seconds
            } catch (InterruptedException ignored) {}
            driver.quit(); // close browser
        }
    }
}

