package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class logoutpage {
WebDriver driver;
@FindBy(xpath="/html/body/div[6]/header/div[1]/div[2]/div[1]/ul/li[2]/a")
WebElement logout;




public logoutpage(WebDriver driver) {
	// TODO Auto-generated constructor stub
	this.driver=driver;
	PageFactory.initElements(driver, this);
}




public void logouti()
{
	logout.click();
}
}
