package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testlogin {
	ChromeDriver driver;
	@Before
	public void chrome() {
		driver =new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	@Test
	public void login()
	{
		driver.findElement(By.name("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("password123");
		driver.findElement(By.name("submit")).click();
	}
	@Test
	public void titleverification()
{
		String actualtitle=driver.getTitle();
		String exptitle="Testlogin";
		if(actualtitle.equals(exptitle))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
	}
	@After
	public void termdown()
	{
		//driver.quit();
	}
}


