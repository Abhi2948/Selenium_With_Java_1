import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SelIntroduction {
    public static void main(String[] args) {
        // Set GeckoDriver system property
//        System.setProperty("webdriver.gecko.driver",
//                "D:\\1.Mypreparation4ccee\\2.Automation QA testing\\Rahul Shetty Selenium\\Drivers\\geckodriver-v0.36.0-win-aarch64.exe");
//        
        // Initialize FirefoxDriver
        WebDriver driver = new FirefoxDriver();
        
        // Open HackerRank dashboard
        driver.get("https://www.hackerrank.com/dashboard");

        // Print page title and URL
        System.out.println("Page Title: " + driver.getTitle());
        System.out.println("Current URL: " + driver.getCurrentUrl());

        // Close the browser
        driver.quit();
    }
}
