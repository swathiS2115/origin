package testpkg;

import org.testng.annotations.Test;

import basepkg.Kpbase;

public class Addpropertytest extends Kpbase {
	
	@Test(priority=0)
	public void addproperty()
	{
		ad.addpropertyclick();
	}
	@Test(priority=1)
	public void propertyfor()
	{
		ad.propertyfor();
	}
	@Test(priority=2)
	public void properylisting()
	{
		ad.propertylisting();
	}
	@Test(priority=3)
	public void properyinfo()
	{
		ad.propertyinfo();
	}
	

}
