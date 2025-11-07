package testpakage;

import java.io.IOException;


import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import basepackage.Report;
import basepackage.baseclass;
import pagepkg.registrationpage;

public class registrationtest extends baseclass {

	@Test
	public void joind() throws IOException, InterruptedException
	{
		test = extent.createTest("Registration Test - verify_registration");
		registrationpage reg =new registrationpage(driver);
		
		reg.reg();
		reg.inputs("Aswathy", "sree","dkreskkfghl5@gmail.com", "boutique","Aswathy@9","Aswathy@9" );
		if(driver.getCurrentUrl().equals("https://demowebshop.tricentis.com/registerresult")) {

		  
		    System.out.println("Registration Successful ❌ (should not happen)");
		    test.pass("Registration Successful");
		    String path = Report.screenshotMethod(driver, "regsuccess");
		    test.addScreenCaptureFromPath(path);

		} else {
		    System.out.println("Registration Failed as expected ✅");
		    test.fail("Registration Failed - invalid data accepted");
		    String path = Report.screenshotMethod(driver, "regfail");
		    test.addScreenCaptureFromPath(path);

		}}}
	
	
	
	
	
	
	
	
	
	

