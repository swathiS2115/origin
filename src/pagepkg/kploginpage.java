package pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class kploginpage {
	WebDriver driver;
	@FindBy(id="ulogin")
	WebElement login;
	
	@FindBy(id="upass")
	WebElement pass;
	
	@FindBy(id="sub_logbtn")
	WebElement loginbutton;
	
	@FindBy(tagName = "a")
	List<WebElement> linklist;
	
	public kploginpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setvalues(String username,String password)
	{
		login.sendKeys(username);
		pass.sendKeys(password);
		
	}
	public void loginclick() 
	{
		loginbutton.click();
	}
	public String url()
	{
		return driver.getCurrentUrl();
	}
	public int linkcount()
	{
		return linklist.size();
	}
	

}
