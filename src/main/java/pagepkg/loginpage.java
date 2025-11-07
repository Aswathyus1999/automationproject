package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginpage {
WebDriver driver;
@FindBy(id="Email")
WebElement username;

@FindBy(id="Password")
WebElement password;
@FindBy(xpath="/html/body/div[6]/header/div[1]/div[2]/div[1]/ul/li[2]/a")
WebElement loginicon;
 
@FindBy(xpath="//button[text()='Log in']")

WebElement logins;



public loginpage(WebDriver driver) {
	// TODO Auto-generated constructor stub
	this.driver=driver;
	PageFactory.initElements(driver,this);
}
public void values(String usergive,String passgive) throws InterruptedException
{
	loginicon.click();
	username.sendKeys(usergive);
	password.sendKeys( passgive);
	Thread.sleep(500);
	logins.click();

}

}
