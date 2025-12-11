package testngpkg;

import static org.junit.jupiter.api.Assertions.assertAll;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class Assertionpgm {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com");
	}
	@Test
	public void test()
	{
		String actualtitle=driver.getTitle();
		String expectation="ebay";
		Assert.assertEquals(actualtitle, expectation,"title verification failed");
	}
	@Test
	public void logo()
	{
		WebElement a=driver.findElement(By.xpath("//*[@id=\"gh-logo\"]"));
		boolean logo=a.isDisplayed();
		Assert.assertTrue(logo );
	}
	@Test
	public void buttontextverification()
	{
		String text=driver.findElement(By.xpath("//*[@id=\"gh-search-btn\"]")).getText();
		String expectedtext="search";
		Assert.assertEquals(text,expectedtext);
		
	}
}
		
	