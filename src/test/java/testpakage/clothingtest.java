package testpakage;
import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.clothingpage;

public class clothingtest extends baseclass
{
	@Test
	public void addclothingdd() throws InterruptedException
	{
		clothingpage clo = new clothingpage(driver);
		clo.addclothing("THANKYOU");
	}
}