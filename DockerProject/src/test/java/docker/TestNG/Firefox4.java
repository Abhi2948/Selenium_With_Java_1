package docker.TestNG;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class Firefox4 {

    @Test
    public void test4() throws MalformedURLException {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--start-maximized");

        WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), options);
        driver.get("https://www.flipkart.com/");
        System.out.println("Title: " + driver.getTitle());
        driver.quit();
    }
}
