package testpakage;

import org.testng.annotations.Test;


import basepackage.baseclass;
import pagepkg.bookspage;
import pagepkg.registrationpage;
import pagepkg.shopping;

public class shoppingtest extends baseclass
{
@Test
public void shops() throws InterruptedException
{
	 
		
	shopping sho = new shopping(driver);
	sho.addshopingitems("Thir", "shivo", "695002", "859393195", "555", "Aswathy", "6523391144006002", "443");
}
}
