package pkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Firstscript {

	public static void main(String[] args) {
		
		// chromedriver
		// fireforcedriver
		//edgedriver
		
		ChromeDriver driver=new ChromeDriver(); //to open chrome browser
		driver.get("https://www.google.com");// get method use-> to load url
		String actualtitle=driver.getTitle();// get title use ->to get the actual title of the application
		String exptitle="google";
		if(actualtitle.equalsIgnoreCase(exptitle))//equalsignorecase use->check only content
		{
			System.out.println("pass");
			
		}
		else
		{
			System.out.println("fail");
		}

	}

}
