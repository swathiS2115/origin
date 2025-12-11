package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Amazonewindowhandler {
	WebDriver driver;
	@BeforeTest
	public void beforetest()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazone.com");
	}
	@Test
	public void test()
	{
		String parentwindow=driver.getWindowHandle();
		driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]")).sendKeys("phones");
		driver.findElement(By.xpath("//*[@div=\"nav-search-submit-button\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"productTitle\"]")).click();
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div/span[1]/div[1]/div[2]/div/div/div/div/span/div/div/div/div[2]/div/div/div[1]/a/h2/span")).click();
		driver.switchTo().newWindow(WindowType.TAB);
		
		
	}

}
