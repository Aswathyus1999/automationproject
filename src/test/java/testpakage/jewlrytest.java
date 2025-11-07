package testpakage;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.jewlrypage;

public class jewlrytest extends baseclass{
	@Test
	public void addjeweldd() throws InterruptedException
	{
		jewlrypage jew = new jewlrypage(driver);
		jew.addjewelAndSetDates("11/26/2025", "11/30/2025");
	}

}
