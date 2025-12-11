package testngpkg;



import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Buttontextverification {
	ChromeDriver driver;
	private String value;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void test()
	{
		String text=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[4]/input")).getAttribute(value);
		String expectedtext="search";
		Assert.assertEquals(text,expectedtext);
		
	}

}
