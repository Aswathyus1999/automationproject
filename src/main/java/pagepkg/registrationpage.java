package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class registrationpage {
WebDriver driver;
@FindBy(xpath="//a[text()='Register']")
WebElement registerbutton;

@FindBy(id="gender-female")
WebElement gender;

@FindBy(id="FirstName")
WebElement firstname;

@FindBy(id="LastName")
WebElement lastname;
  
@FindBy(id="Email")
WebElement email;
 
@FindBy(id="Company")
WebElement mycompany;

@FindBy(id="Newsletter")
WebElement news;

@FindBy(id="Password")
WebElement password
;

@FindBy(id="ConfirmPassword")
WebElement conpass;

@FindBy(id="register-button")
WebElement register;


public registrationpage(WebDriver driver) {
	// TODO Auto-generated constructor stub
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
public void reg()
{
	registerbutton.click();
	gender.click();
}
public void inputs(String fname,String lname, String mail, String comname,String pass,String conformpass ) throws InterruptedException

{
	firstname.sendKeys(fname);
	lastname.sendKeys(lname);
	email.sendKeys(mail);
	mycompany.sendKeys(comname);
	
	Thread.sleep(500);
	password.sendKeys(pass);
	conpass.sendKeys(conformpass);
	register.click();
}
}
 