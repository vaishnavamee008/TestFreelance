package Objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class GoogleSearch {

	WebDriver driver;

	public GoogleSearch(WebDriver driver) {

		this.driver = driver;
	}
 By searchbox=By.xpath("//*[@id='APjFqb']");
 
 
 public void searchgoogle(String searchinput) throws InterruptedException
 {
	 driver.findElement(searchbox).sendKeys(searchinput);
		Thread.sleep(10000);
 }
}


