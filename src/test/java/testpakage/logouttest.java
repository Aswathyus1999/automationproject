package testpakage;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.logoutpage;
import pagepkg.registrationpage;

public class logouttest  extends baseclass{
	@Test
	public void logouting() throws InterruptedException
	{
		


		
		
		logoutpage out = new logoutpage(driver);
		out.logouti();
	}

}
