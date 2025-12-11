package testngpkg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Windowhandle {
	WebDriver driver;
	@BeforeTest
	public void beforetest()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/popup.php");
	}
	@Test
	public void test() throws Exception
	{
		String parentwindow= driver.getWindowHandle(); //current window
		driver.findElement(By.xpath("/html/body/p[1]/a")).click();
	     Set<String>tabdetails=driver.getWindowHandles();//multiple tab details
	     for(String handle:tabdetails)
	     {
	    	 if(!handle.equalsIgnoreCase(parentwindow))
	    	 {
	    		 driver.switchTo().window(handle);
	    		 driver.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("xyz@gmail.com");
	    		 Thread.sleep(1000);
	    	 }
	     }
	     driver.switchTo().window(parentwindow);
		
	}
	 
	

}
