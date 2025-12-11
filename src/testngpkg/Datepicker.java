	package testngpkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepicker {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		 driver=new ChromeDriver();
		 driver.get("https://demo.automationtesting.in/Datepicker.html");
	}
	@Test
	public void test()
	{
		while(true)
		{
		driver.findElement(By.xpath("//*[@id=\"datepicker1\"]")).click();
		String monthtext=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
		String expectedmonth="November 2025";
		if(monthtext.equals(expectedmonth))
		{
			System.out.println(monthtext);
			break;
		}
		else
		{
			driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span")).click();
		}
		}
	
		List<WebElement>dates=driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
		for(WebElement dateelement:dates)
		{
			String date=dateelement.getText();
			if(date.equals("10"))
			{
				dateelement.click();
				break;
			}

		}
				

		}
	}

