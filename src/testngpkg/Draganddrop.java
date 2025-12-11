package testngpkg;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Draganddrop {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
	
		
	}
	@Test
	public void test() throws Exception
	{
		WebElement amountD=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		WebElement dropamountD=driver.findElement(By.xpath("//*[@id=\"amt7\"]"));
		WebElement accountD=driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));
		WebElement dropaccountD=driver.findElement(By.xpath("//*[@id=\"bank\"]"));
		
		Thread.sleep(1000);
		WebElement amountc=driver.findElement(By.xpath("//*[@id=\"credit1\"]/a"));
		WebElement dropamountc=driver.findElement(By.xpath("//*[@id=\"loan\"]/li"));
		WebElement accountc=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		WebElement dropaccountc=driver.findElement(By.xpath("//*[@id=\"amt8\"]/li"));
		
	    Actions act=new Actions(driver);
		act.dragAndDrop(amountD, dropamountD);
		act.dragAndDrop(accountD, dropaccountD);
		
		act.dragAndDrop(amountc, dropamountc);
		act.dragAndDrop(accountc, dropaccountc);
		
		act.perform();
		//WebElement a=driver.findElement(By.xpath("/html/body/div[1]"));
		//boolean perfect=a.isDisplayed();
		//Assert.assertTrue(perfect);
		
				
		
	}

}
