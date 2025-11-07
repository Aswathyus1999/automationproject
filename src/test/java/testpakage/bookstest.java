package testpakage;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.bookspage;

public class bookstest extends baseclass {
	@Test
	public void addbooksd() throws InterruptedException
	{
		bookspage boo = new bookspage(driver);
		boo.books();
	}

}
