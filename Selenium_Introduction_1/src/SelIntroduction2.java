import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class SelIntroduction2 {
	public static void main(String[] args) {
		// Set Edge Driver system property
//		edge driver link : https://developer.microsoft.com/en-us/microsoft-edge/tools/webdriver/?form=MA13LH#downloadsF
//		chrome driver link : https://googlechromelabs.github.io/chrome-for-testing/
		System.setProperty("webdriver.edge.driver",
				"D:\\1.Mypreparation4ccee\\2.Automation QA testing\\Rahul Shetty Selenium\\Drivers\\edgedriver_win64\\msedgedriver.exe");
		// Initialize EdgeDriver
		WebDriver driver = new EdgeDriver();
		// Open HackerRank dashboard
		driver.get("https://www.hackerrank.com/dashboard");

		// Print page title and URL
		System.out.println("Page Title: " + driver.getTitle());
		System.out.println("Current URL: " + driver.getCurrentUrl());

		// Close the browser
		driver.quit();
	}
}
