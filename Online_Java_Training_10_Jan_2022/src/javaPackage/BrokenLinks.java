package javaPackage;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrokenLinks {
    public static void main(String[] args) throws IOException {
    	
    	WebDriverManager.chromedriver().setup();
       // System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.eddymens.com/blog/page-with-broken-pages-for-testing-53049e870421");

        List<WebElement> links = driver.findElements(By.tagName("a"));
        for (WebElement link : links) {
            String url = link.getAttribute("href");
            if (url == null || url.isEmpty() || 
                !(url.startsWith("http://") || url.startsWith("https://"))) {
                continue;
            }
            verifyLink(url);
        }
        driver.quit();
    }

    public static void verifyLink(String linkUrl) {
        try {
            URL u = new URL(linkUrl);
            HttpURLConnection conn = (HttpURLConnection) u.openConnection();
            conn.setRequestMethod("HEAD");
            conn.setConnectTimeout(5000);
            conn.connect();
            int code = conn.getResponseCode();
            if (code >= 400) {
                System.out.println(linkUrl + " is broken (" + code + ")");
            } else {
                System.out.println(linkUrl + " is valid (" + code + ")");
            }
        } catch (Exception e) {
            System.out.println(linkUrl + " is broken (exception)");
        }
    }
}

