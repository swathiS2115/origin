package testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testngDemo {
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
	@Test(priority = 2, invocationCount = 3)
	public void test1()
	{
		System.out.println("test1");
		
	}
	@Test(priority = 1, enabled = false)
	public void test2()
	{
		System.out.println("test2");
		
	}
	@Test(priority = 4,dependsOnMethods = {"test4"})
	public void test3()
	{
		System.out.println("test3");
		
	}
	@Test(priority = 3)
	public void test4()
	{
		System.out.println("test4");
		
	}
	@AfterMethod
	public void aftermethod()
	{
		System.out.println("reporting");
	}
	@AfterTest
	public void aftertest()
	{
		System.out.println("browser close");
	}

}
