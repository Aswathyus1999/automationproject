package testpakage;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.giftpage;

public class gifttest extends baseclass {
@Test
public void addgiftsdd() throws InterruptedException
{
	giftpage gif = new giftpage(driver);
	gif.onlygifts("Tara", "tara999@gmail.com", "aswathy", "aswathy994@gmail.com", "Iam here for you", "tara", "aswathy", "I will come", "Tara", "aswathy", "Be happy");
}
}
