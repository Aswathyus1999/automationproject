package testpakage;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.computerpage;

;

public class computertest extends baseclass {
	
@Test
public void computersdd() throws InterruptedException
{
	computerpage comp = new computerpage(driver);
	comp.openComputersSection();
	comp.openDesktopsSection();	
	try {
		comp.addBuildYourComputerProduct();
	} catch (InterruptedException e) {
		e.printStackTrace();
	}
	try {
		comp.addAllDesktopProducts();
	} catch (InterruptedException e) {
		
		e.printStackTrace();
		
	}
}






}
