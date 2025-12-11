package testngpkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Rishiherbalindia {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://rishiherbalindia.linker.store/");
	}
	
	@Test
	public void logoverify()
	{
		WebElement a=driver.findElement(By.xpath("//*[@id=\"logo\"]/a/img"));
		boolean logo=a.isDisplayed();
		if(logo)
		{
			System.out.println("displayed");
		}
		else
		{
			System.out.println("not displayed");
		}
	}
	@Test
	public void linkcount()
	{
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println("total no of links="+links.size());
	}
	
	@Test
	public void textverification()
	{
		WebElement healthtext=driver.findElement(By.xpath("//*[@id=\"menu\"]/ul/li[2]/a"));
		boolean s=healthtext.isDisplayed();
		if(s)
		{
			System.out.println("text is displayed");
		}
		else
		{
			System.out.println("text is not displayed");
		}
	}

	
	@Test
	public void skin() throws InterruptedException
	{
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"menu\"]/ul/li[4]/a")).click();
	}
	@Test
	public void sortby() throws InterruptedException
	{
		Thread.sleep(1000);
		WebElement sort=driver.findElement(By.xpath("//*[@id=\"input-sort\"]"));
		Select sortby=new Select(sort);
		sortby.selectByContainsVisibleText("Price (Low > High)");
	}

	
	@Test
	
	public void myaccount(String email,String password) throws InterruptedException
	
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/a/span")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/ul")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[2]")).sendKeys(email);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[1]/label")).sendKeys(password);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form")).click();
		
		
	}
		
		
		
	

}
