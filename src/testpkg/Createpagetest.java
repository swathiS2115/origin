package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Baseclass;

import pagepkg.Createpage;

public class Createpagetest extends Baseclass{
	
	@Test(priority = 1)
	public void createapage()
	{
		c.createpageclick();
		String actualtitle=c.titleverification();
		Assert.assertEquals(actualtitle, "Facebook");
	}
	@Test(priority = 2)
	public void signupclick()
	{
		c.signupclick();
	}
	@Test(priority = 3)
	public void contentverificationtest()
	{
		String source=c.contentverification();
		Assert.assertTrue(source.contains("Create a Page"));
	}
	@Test(priority = 4)
	public void counttest()
	{
		int count=c.linkcount();
		System.out.println("Link count : "+count);
Assert.assertTrue(count==50); //more than 20 links
		
		
		
	}
		
	
		
		
	

}
