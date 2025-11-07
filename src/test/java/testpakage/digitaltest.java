package testpakage;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.digitalpage;

public class digitaltest extends baseclass{
	@Test
	public void digitaladdddd() throws InterruptedException
	{
		digitalpage digi= new digitalpage(driver);
		digi.additems();
	}

}
