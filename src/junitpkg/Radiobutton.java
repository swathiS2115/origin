package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobutton {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
	}
	@Test
	public void radiobuttonmethod()
	{
		WebElement button=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/label"));
		boolean a=button.isSelected();
		if(a)
		{
			System.out.println("selected");
		}
		else
		{
			System.out.println("not selected");
		}
	}

}
