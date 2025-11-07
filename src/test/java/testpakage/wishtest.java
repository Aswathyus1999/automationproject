package testpakage;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.registrationpage;
import pagepkg.wishpage;

public class wishtest extends baseclass {
	@Test
	public void wishingss() throws InterruptedException
	{
		
		
		
		
		
		
		wishpage wi=new wishpage(driver);
		wi.wishing("aswathysree994@gmail.com", "buy");
	}

}
