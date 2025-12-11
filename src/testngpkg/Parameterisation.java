package testngpkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterisation {
	@Parameters("v")
	@Test
	public void parameter(String v)
	{
		System.out.println("value="+v);
	
	}

}
