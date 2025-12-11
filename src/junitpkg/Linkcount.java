package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.By;
import org.openqa.selenium.By.ByLinkText;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.api.common.Value;

public class Linkcount {
	
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
	@Test
	public void linkcount()
	{
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println("Total no of links="+links.size());
		
		for(WebElement link:links)
		{
			String LinkText=link.getText();
			String url=link.getAttribute("href");
			System.out.println(LinkText+" "+url);
		}
	}
	
	
	

}
