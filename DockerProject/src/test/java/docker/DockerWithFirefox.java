package docker;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class DockerWithFirefox {

	public static void main(String[] args) throws MalformedURLException {
		// Define Firefox options
		FirefoxOptions options = new FirefoxOptions();
		options.addArguments("--disable-dev-shm-usage"); // avoid resource issues in Docker
		WebDriver driver = new FirefoxDriver(options);
		driver.get("https://opensource-demo.orangehrmlive.com/");
		// Connect to Selenium Grid (Docker)
		URL gridUrl = new URL("http://localhost:4444/wd/hub");
		// Test

		System.out.println("Title of the Home page: " + driver.getTitle());

		driver.quit();
	}
}
