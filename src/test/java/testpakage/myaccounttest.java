package testpakage;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.myaccountpage;
import pagepkg.registrationpage;


public class myaccounttest extends baseclass
{
@Test
public void accontdetails() throws InterruptedException
{
	
	
	 
	myaccountpage acc = new myaccountpage(driver);
	acc.accounts("Aswathy@9", "Aswathy@89", "Aswathy@89", "aswathyddd@gmail.com");
}
}
