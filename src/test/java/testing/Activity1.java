package testing;

import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.*;
import org.openqa.selenium.chrome.*;


public class Activity1 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://google.com");
		// driver.quit();
		WebDriver fdriver = new FirefoxDriver();
		fdriver.get("https://google.com");
		//driver.quit();
	}

}
