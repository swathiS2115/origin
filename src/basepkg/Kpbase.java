package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkg.Addpropertypage;
import pagepkg.kploginpage;



public class Kpbase {
	public static WebDriver driver;
	public kploginpage kl;
	public Addpropertypage ad;
	
	@BeforeClass
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	
	@BeforeMethod
	public void method()
	{
		kl=new kploginpage(driver);
		ad=new Addpropertypage(driver);
	}
	
	

}
