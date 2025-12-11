package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebooklogin {
	ChromeDriver driver;
	
	
	@Before
	public void chrome()
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
	}
		@Test
		public void login() {
			driver.findElement(By.name("email")).sendKeys("swa@67gmail.com");
			driver.findElement(By.id("pass")).sendKeys("swa12");
			driver.findElement(By.name("login")).click();
			
	}
		@After
		public void endup()
		{
			//driver.quit();
		}
		
	
		

}
