package testngpkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Rightanddoubleclick {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
	}
	@Test
	public void test() throws InterruptedException
	{
		//right click
		Thread.sleep(2000);
		WebElement right=driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		Actions act=new Actions(driver);
		act.contextClick(right).perform(); 
		
		// select edit
		 driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1] ")).click();
		
		
		//handle the alert
		driver.switchTo().alert().accept();
		
		//double click
		
		Thread.sleep(2000);		
		WebElement doubleclick=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		act.doubleClick(doubleclick).perform();
			
		//handle the doubleclick
		
	        Alert n = driver.switchTo().alert();
	        String alerttext=n.getText();
	        Thread.sleep(1000);
	         n.accept();
	        System.out.println("alerttext="+alerttext);
		   
		}
}
