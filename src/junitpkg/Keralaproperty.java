package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.annotation.Testable;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keralaproperty {
	ChromeDriver driver;
	
	@Before
	public void chrome()
	{
		 driver=new ChromeDriver();
		 driver.get("https://keralaproperty.in/member/login/");
		
	}
	
	@org.junit.Test
	
	public void login()
	{
		driver.findElement(By.xpath("//input[@name='ulogin']")).sendKeys("Swathi");
		driver.findElement(By.xpath("//input[@name='upass']")).sendKeys("Swathi1234");
		driver.findElement(By.xpath("//input[@id='sub_logbtn']")).click();
	}
	
	@After
	public void endup()
	{
		//driver.quit();
	}

}
