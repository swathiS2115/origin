package testngpkg;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandler {
	WebDriver driver;
	@BeforeTest
	public void beforetest()
	{
		driver=new ChromeDriver();
	}
	@Test
	public void test()
	{
		driver.get("https://demo.guru99.com/popup.php");
		driver.findElement(By.xpath("/html/body/p[1]/a")).click();
		driver.switchTo().newWindow(WindowType.TAB);//to open new tab
		
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.get("https://www.ebay.com");
		driver.switchTo().newWindow(WindowType.TAB);
		
		ArrayList<String> li=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(li.get(0));
		
		
		
	}

}
