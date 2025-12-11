package pkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Textverification {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("http://www.google.com");
		String source=driver.getPageSource();
		if(source.contains("Gmail"))//.contains is used to check if one string present inside another string
		{
			System.out.println("Text is present");
			
		}
		else
		{
			System.out.println("not present");
		}
		driver.quit(); //to close browser
		//driver.close(); //to close current tab
	}

}
