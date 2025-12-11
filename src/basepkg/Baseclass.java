package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkg.Createpage;

public class Baseclass {
	public static WebDriver driver;
	public Createpage c;
	
	@BeforeClass
	public void setup()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
	}
	@BeforeMethod
	public void method()
	{
		c=new Createpage(driver);
	}

	@AfterTest
	public void teardown()
	{
		driver.quit();
	}
}
