package testpkg;


import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Fbloginpage;

public class Fblogintest extends Baseclass{
	

	@Test
	public void logintest() {

		Fbloginpage loginpage=new Fbloginpage(driver);
		loginpage.setvalues("xyz@gmail.com","as23");
		loginpage.loginclick();
		driver.navigate().back();
	}

}
