package tests_Scenarios;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Objects.GoogleSearch;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestMethos_Googlesearch {
	
	
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://www.google.com/");
		
	}
	
	@Test
	public void serchoperation() throws InterruptedException {
		GoogleSearch page= new GoogleSearch (driver);
		page.searchgoogle(" Vagharela bhinda nu shhak");
	
	}
	
	@AfterTest
	public void afterTest (){
		driver.close();
	}
	
	

}
