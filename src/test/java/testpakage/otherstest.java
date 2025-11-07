package testpakage;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.cellphonepage;
import pagepkg.otherspage;

public class otherstest extends baseclass
{
@Test
public void addothersddd() throws InterruptedException
{
	
	cellphonepage cell= new cellphonepage(driver);
	cell.addphones();
	otherspage oth= new otherspage(driver);
	oth.addothers();
}
}
