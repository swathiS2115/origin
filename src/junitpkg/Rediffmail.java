package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rediffmail {
	ChromeDriver driver;
	
	@Before
	public void chrome()
	{
		driver=new ChromeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
	}
	@Test
	public void submit()
	{
		driver.findElement(By.xpath("//form[@name='register_mail']/div/div[2]/input")).sendKeys("Swathi");
		driver.findElement(By.xpath("//input[contains(@password,'login')])")).sendKeys("21@sa");
		driver.findElement(By.xpath("//form[@name='register_mail']")).sendKeys("swathi@21gmail.com");
		driver.findElement(By.xpath("//form[@name='register_mail']")).sendKeys("swa@12");
	


}
}
