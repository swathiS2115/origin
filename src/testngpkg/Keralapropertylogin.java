package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class Keralapropertylogin {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	@Test
	public void test() throws Exception
	{
		driver.findElement(By.xpath("//*[@id=\"ulogin\"]")).sendKeys("swathisukumaran12@gmail.com");
		driver.findElement(By.xpath("//*[@id=\"upass\"]")).sendKeys("1234");
		driver.findElement(By.xpath("//*[@id=\"sub_logbtn\"]")).click();
		
		Thread.sleep(1000);
		String actualurl= driver.getCurrentUrl();
		String expurl="https://keralaproperty.in/member/myhome/";
		
		Assert.assertEquals(actualurl, expurl);
		
	}

}
