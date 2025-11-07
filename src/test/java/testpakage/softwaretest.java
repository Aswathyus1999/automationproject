package testpakage;


import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.Notebook;
import pagepkg.computerpage;
import pagepkg.softwarepage;

public class softwaretest extends baseclass {
	@Test
	public void addsofproductsddd() throws InterruptedException
	{
		
		Notebook no = new Notebook(driver);
		no.addAllNotebookProducts();
		softwarepage sof = new softwarepage(driver);
	    sof.addsoftwareproducts();
	}
	
}
