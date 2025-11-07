package testpakage;

import org.testng.annotations.Test;


import basepackage.baseclass;
import pagepkg.Notebook;


public class notebooktest extends baseclass {
	@Test
	public void notebookdd() throws InterruptedException {
	
		
		
	Notebook no = new Notebook(driver);
	no.addAllNotebookProducts();
	
	}}
	
	

	
