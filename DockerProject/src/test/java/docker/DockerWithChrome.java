package docker;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DockerWithChrome {
    public static void main(String[] args) throws MalformedURLException {
        // Set Chrome options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized"); // example option
        // options.addArguments("--headless"); // uncomment if you want headless mode

        // Initialize WebDriver
        WebDriver driver = new ChromeDriver(options);

        driver.get("https://opensource-demo.orangehrmlive.com/");
        URL gridUrl = new URL("http://localhost:4444/wd/hub");
        System.out.println("Title: " + driver.getTitle());

        driver.quit();
    }
}
