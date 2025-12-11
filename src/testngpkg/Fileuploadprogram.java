package testngpkg;

import java.awt.AWTException;
import java.awt.Event;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Fileuploadprogram {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
	}
	@Test
	public void filebuttonclick() throws Exception
	{
		driver.get("https://www.ilovepdf.com/pdf_to_word");
		driver.findElement(By.xpath("//*[@id=\"pickfiles\"]")).click(); //button click
		
		fileuploads("C:\\Users\\swath\\Downloads\\Mathematics- 3-2022.pdf");
		
	}
	public void fileuploads(String filepath) throws AWTException {
		StringSelection strseSelection=new StringSelection(filepath); //clipboard access
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(strseSelection, null);
		
		Robot robot=new Robot();
		robot.delay(3000);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		
	}


}
