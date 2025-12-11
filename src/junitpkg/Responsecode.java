package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;

import org.junit.Test;

public class Responsecode {
	
	String link="https://www.facebook.com";
	@Test
	public void test() throws Exception
	{
		URI Ob=new URI(link);
		HttpURLConnection con=(HttpURLConnection)Ob.toURL().openConnection();
		con.connect();
		int code=con.getResponseCode();
		System.out.println(code);
		if(code==200)
		{
			System.out.println("successful"+link);
		}
		
	}

}
