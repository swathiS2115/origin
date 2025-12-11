package pagepkg;


import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Createpage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"reg_pages_msg\"]/a")
	WebElement createapage;
	
	@FindBy(xpath="//*[@id=\"blueBarDOMInspector\"]/div/div[2]/div/div/span/a")
	WebElement signup;
	
	@FindBy(tagName = "a")
	List<WebElement> linklist;
	
	
	public Createpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void createpageclick()
	{
		createapage.click();
	}
	public String titleverification()
	{
		return driver.getTitle();
	}
	public void signupclick()
	{
		signup.click();
	}
	public String contentverification()
	{
		return driver.getPageSource();
	}
	
	public int linkcount()
	{
		return linklist.size();
	}
	
	

}
