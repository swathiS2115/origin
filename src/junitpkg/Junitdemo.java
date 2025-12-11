package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Junitdemo {
	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
	}
	@Test
	public void testVerification()
	{
		String actualtitle=driver.getTitle();
		String exp="facebook";
		if(actualtitle.equals(exp))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
	}
}
	@Test
	public void textverification()
	{
		String source=driver.getPageSource();
		if(source.contains("facebook"))
		{
			System.out.println("Text is presented");
		}
		else
		{
			System.out.println("Not presented");
		}
	}
	
	@After
	public void termdown()
	{
		driver.quit();
	}
}
