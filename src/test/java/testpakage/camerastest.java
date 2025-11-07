package testpakage;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.cameraspage;

public class camerastest extends baseclass {
	@Test
	public void addcamproductsd() throws InterruptedException
	{
		cameraspage cam = new cameraspage(driver);
		cam.camproducts();
		cam.selectSortingOption("Price: Low to High");
		
	} 

}
