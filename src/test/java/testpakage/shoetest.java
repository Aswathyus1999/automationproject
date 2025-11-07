package testpakage;

import java.util.concurrent.TimeoutException;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.shoepage;

public class shoetest extends baseclass{
@Test
public void addshoesdd() throws InterruptedException, TimeoutException
{
	shoepage sh = new shoepage(driver);
	sh.addsizeandshoes();
}
}
