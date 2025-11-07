package testpakage;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.accessoriespage;
import pagepkg.clothingpage;

public class accessoriestest extends baseclass {
	@Test
	public void addaccessoriesd() throws InterruptedException
	{
		
		clothingpage clo = new clothingpage(driver);
		clo.addclothing("THANKYOU");
		accessoriespage access = new accessoriespage(driver);
		access.addaccessories();
	}
	

}
