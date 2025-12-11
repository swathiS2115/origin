package junitpkg;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Elementscreenshot {
	ChromeDriver driver;
	@Before
	public void chrome()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/swath/OneDrive/Desktop/alert.html");
	}
	@Test
	public void screenshot() throws Exception
	{
		WebElement button=driver.findElement(By.xpath("/html/body/input[1]"));
		File s=button.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s, new File("./screenshot/alertbutton.png"));
	}
	

}
