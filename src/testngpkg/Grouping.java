package testngpkg;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Grouping {
	@BeforeTest
	public void setup()
	{
		System.out.println("browser open");
		
	}
	@BeforeMethod
	public void urlloading() 
	{
		System.out.println("url loading");
	}
	@Test(groups= {"smoke"})
	public void tes1()
	{
		System.out.println("test 1");
	}
	@Test(groups= {"sanity"})
	public void test2()
	{
		System.out.println("test 2");
	}
	@Test
	public void test3()
	{
		System.out.println("test 3");
	}

}
