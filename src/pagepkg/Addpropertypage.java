package pagepkg;

import java.awt.Label;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;


public class Addpropertypage {
	WebDriver driver;
	@FindBy(xpath="/html/body/div[3]/div/div/div[1]/div/ul/li[3]")
	WebElement addproperty;
	
	@FindBy(id="proptype")
	WebElement propertyfor;
	
	@FindBy(id="listtype")
	WebElement listingplan;
	
	@FindBy(id="plabel")
	WebElement propertylabel;
	
	@FindBy(id="pcategory")
	WebElement category;
	
	@FindBy(id="pcost")
	WebElement price ;
	
	@FindBy(id="pbed")
	WebElement bed;
	
	@FindBy(id="pbath")
	WebElement bath;
	
	@FindBy(id="pdistrict")
	WebElement district;
	
	@FindBy(id="plocation")
	WebElement location;
	
	@FindBy(id="paddress")
	WebElement address;
	
	@FindBy(id="psummary")
	WebElement title;
	
	public Addpropertypage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void addpropertyclick() {
		addproperty.click();
	}
	
	public void propertyfor()
	{
		Select property=new Select(propertyfor);
		property.selectByValue("rental");
	}
        public void propertylisting()
        {
		Select listing=new Select(listingplan);
		listing.selectByValue("featured listing");
	}
	
	public void propertyinfo()
	{
		propertylabel.sendKeys("xyzz");
		Select categorys=new Select(category);
		categorys.selectByValue("house");
		 price.sendKeys("10000");
		 bed.sendKeys("5");
		 bath.sendKeys("7");
		 Select districts=new Select(district);
		 districts.selectByValue("palakkad");
		 Select locations=new Select(location);
		 locations.selectByValue("kanjikode");
		 address.sendKeys("abcde");
		 title.sendKeys("fghjj");
		
		
		
		
		
		
		
		
		
		
	}

}
