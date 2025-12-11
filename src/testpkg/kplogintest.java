package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Kpbase;
import pagepkg.kploginpage;

public class kplogintest extends Kpbase{
	
	@Test
		public void Keralaproperty() throws Exception
	   { 
         kl.setvalues("swathisukumaran13@gmail.com", "swa@21" );
         kl.loginclick();
        Thread.sleep(2000);
        String currenturl=kl.url();
        System.out.println(currenturl);
        Assert.assertEquals(currenturl, "https://keralaproperty.in/member/myhome");
        kl.linkcount();
        System.out.println(kl.linkcount());
		}
}


