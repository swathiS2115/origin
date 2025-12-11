package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazone {
	ChromeDriver driver;
	@Before
	public void chrome()
	{
		 driver=new ChromeDriver();
		 driver.get("https://www.amazon.in/s?k=phones&crid=VDKTKWL6GTL&sprefix=phones%2Caps%2C360&ref=nb_sb_noss_2");
		 
	}
	@Test
	public void amazone()
	{
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("phones"); //phone text
		driver.findElement(By.xpath("//form[@id='nav-search-bar-form']/div[3]/div/span/input")).click(); //search button
		driver.findElement(By.xpath("//div[@id='nav-cart-count-container']")).click(); //cart
		driver.findElement(By.xpath("//div[@id='nav-main']")).click(); //sell
		driver.findElement(By.xpath("//div[@id='nav-main']")).click(); //hamburger
	}
	@After
	public void setup()
	{
		//driver.quite();
	}

}
