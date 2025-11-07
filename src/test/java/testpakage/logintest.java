package testpakage;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

import org.testng.annotations.Test;

import basepackage.Report;
import basepackage.baseclass;
import pagepkg.Notebook;
import pagepkg.accessoriespage;
import pagepkg.bookspage;
import pagepkg.cameraspage;
import pagepkg.cellphonepage;
import pagepkg.clothingpage;
import pagepkg.computerpage;
import pagepkg.customerservicepage;
import pagepkg.digitalpage;
import pagepkg.giftpage;
import pagepkg.informationpage;
import pagepkg.jewlrypage;
import pagepkg.loginpage;
import pagepkg.logoutpage;
import pagepkg.myaccountpage;
import pagepkg.otherspage;
import pagepkg.registrationpage;
import pagepkg.shoepage;
import pagepkg.shopping;





public class logintest extends baseclass{
	@Test
	public void verify_login() throws IOException, InterruptedException, TimeoutException
	{
		
		test = extent.createTest("Login Test - verify_login");
		computerpage comp = new computerpage(driver);
		comp.openComputersSection();
		comp.openDesktopsSection();	
		try {
			comp.addBuildYourComputerProduct();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		try {
			comp.addAllDesktopProducts();
		} catch (InterruptedException e) {
			
			e.printStackTrace();
			
		}
		
		
		Notebook no = new Notebook(driver);
		no.addAllNotebookProducts();
		
		cellphonepage cell= new cellphonepage(driver);
		cell.addphones();
		otherspage oth= new otherspage(driver);
		oth.addothers();
		
		cameraspage cam = new cameraspage(driver);
		cam.camproducts();
		cam.selectSortingOption("Price: Low to High");
		
		clothingpage clo = new clothingpage(driver);
		clo.addclothing("THANKYOU");
		accessoriespage access = new accessoriespage(driver);
		access.addaccessories();
		
		shoepage sh = new shoepage(driver);
		sh.addsizeandshoes();
		
		
		digitalpage digi= new digitalpage(driver);
		digi.additems();

		bookspage boo = new bookspage(driver);
		boo.books();
		
		jewlrypage jew = new jewlrypage(driver);
		jew.addjewelAndSetDates("11/26/2025", "11/30/2025");
	
		giftpage gif = new giftpage(driver);
		gif.onlygifts("Tara", "tara999@gmail.com", "aswathy", "aswathy994@gmail.com", "Iam here for you", "tara", "aswathy", "I will come", "Tara", "aswathy", "Be happy");
	
		shopping sho = new shopping(driver);
		sho.addshopingitems("Thir", "shivo", "695002", "859393195", "555", "Aswathy", "6523391144006002", "443");
	
		myaccountpage acc = new myaccountpage(driver);
		acc.accounts("Aswathy@9", "Aswathy@89", "Aswathy@89", "aswathyddd@gmail.com");
	
		customerservicepage cus = new customerservicepage(driver);
		cus.doactivities("hat", "happy", "happiness", "illusion");
		
		informationpage infors= new informationpage(driver);
		infors.informadd("tara", "good");
		
		logoutpage out = new logoutpage(driver);
		out.logouti();
	
	
	
		loginpage log = new loginpage(driver);
		log.values("dkresjfghffl5@gmail.com", "Aswathy@89");
		Thread.sleep(2000);

		// Validate login
		if(driver.getPageSource().contains("Log out")) 
		{
		    System.out.println("LOGIN SUCCESS ✅");
		    test.pass("Login Successful");

		    String path = Report.screenshotMethod(driver, "login_success");
		    test.addScreenCaptureFromPath(path);
		}
		else 
		{
		    System.out.println("LOGIN FAILED ❌");
		    test.fail("Login Failed - Invalid credentials or site issue");

		    String path = Report.screenshotMethod(driver, "login_fail");
		    test.addScreenCaptureFromPath(path);
		}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}}
		
	
	
		
		
		
		
	
