package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.base.Verify;

public class Linkvalidation {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
	}
	@Test
	public void test()
	{
		List<WebElement> lin=driver.findElements(By.tagName("a"));
		System.out.println("total no of links="+lin.size());
		for (WebElement ele:lin)
		{
			String linkString=ele.getAttribute("href");
			verifylink(linkString);
		}
			
			}
		private void verifylink(String link)
		{
			try {
				URI ob=new URI(link);
				HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
				con.connect();
				if(con.getResponseCode()==200) {
					System.out.println("successfull----"+link);
				}
				else if(con.getResponseCode()==404)
				{
					System.out.println("broken link---"+link);
				}
				else
				{
					System.out.println("other response code");
				}
			}
			catch(Exception e)
			{
				System.out.println(e.getMessage());
			}
	}
	
	
	

}
