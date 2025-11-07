package testpakage;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.customerservicepage;

public class customerservicetest extends baseclass {
@Test
public void addcustomerservices()
{
	customerservicepage cus = new customerservicepage(driver);
	cus.doactivities("hat", "happy", "happiness", "illusion");
}
}
