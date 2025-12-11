package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Fileupload {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
	}
	@Test
	public void fileupload()
	{
		driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]")).sendKeys("C:\\Users\\swath\\Downloads\\Mathematics- 3-2022.pdf");
		WebElement checkbox=driver.findElement(By.xpath("//*[@id=\"terms\"]"));
		if(checkbox.isSelected())
		{
			System.out.println("check box is selected");
		}
		else
		{
			checkbox.click();
		}
		WebElement button=driver.findElement(By.xpath("//*[@id=\"submitbutton\"]"));
		if(button.isDisplayed())
		{
			System.out.println("button is displayed");
		}
		else
		{
			System.out.println("button is not enabled");
		}
		button.click();
		WebElement text=driver.findElement(By.xpath("//center[normalize-space()='1 file has been successfully uploaded.']"));
		String text1=text.getText();
		System.out.println(text1);
	}

}
