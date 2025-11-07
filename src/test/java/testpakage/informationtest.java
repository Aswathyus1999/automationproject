package testpakage;

import java.io.IOException;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepkg.informationpage;

public class informationtest extends baseclass {
@Test
public void addall() throws InterruptedException, IOException
{
	

	informationpage infors= new informationpage(driver);
	infors.informadd("tara", "good");
	
	}}