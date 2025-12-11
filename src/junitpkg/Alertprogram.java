package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertprogram {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		 driver=new ChromeDriver();
		 driver.get("file:///C:/Users/swath/OneDrive/Desktop/alert.html");
	}
	@Test
	public void alertHandling()
	{
		driver.findElement(By.xpath("/html/body/input[1]")).click();
		Alert a=driver.switchTo().alert();
		String alerttext=a.getText();
		a.accept(); //to accept the alert
		System.out.println("Alert text="+alerttext);
		//a.dismiss();//to cancel the alert
		driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("abc");
		driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("abc123");
		
		
	}
	

}
