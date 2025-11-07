package testpakage;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.cellphonepage;

public class cellphonetest extends baseclass
{
@Test
public void addphoned() throws InterruptedException
{
	cellphonepage cell= new cellphonepage(driver);
	cell.addphones();
}
}
