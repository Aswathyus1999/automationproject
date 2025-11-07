package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class informationpage {
WebDriver driver;
@FindBy(xpath="/html/body/div[6]/footer/section[1]/nav/div[1]/div/div[1]/a")
WebElement sitemap;
@FindBy(xpath="/html/body/div[6]/footer/section[1]/nav/div[1]/div/div[2]/a")
WebElement shipping;
@FindBy(xpath="/html/body/div[6]/footer/section[1]/nav/div[1]/div/div[3]/a")
WebElement privacy;
@FindBy(xpath="/html/body/div[6]/footer/section[1]/nav/div[1]/div/div[4]/a")
public
WebElement condition;
@FindBy(xpath="/html/body/div[6]/footer/section[1]/nav/div[1]/div/div[5]/a")
public
WebElement about;
@FindBy(xpath="/html/body/div[6]/footer/section[1]/nav/div[1]/div/div[6]/a")
WebElement contanct;
@FindBy(id="FullName")
WebElement name;
@FindBy(id="Email")
WebElement mailss;
@FindBy(id="Enquiry")
WebElement enq;
@FindBy(name="send-email")
WebElement submit;

public informationpage(WebDriver driver) {
	// TODO Auto-generated constructor stub
	this.driver=driver;
	PageFactory.initElements(driver, this);
}

public void informadd(String nam,String msg) throws InterruptedException
{
	Thread.sleep(3000);
	sitemap.click();
	shipping.click();
	
	privacy.click();
	

	condition.click();
	

	about.click();
	contanct.click();
	name.sendKeys(nam);
	//mailss.sendKeys(mai);
	enq.sendKeys(msg);
	submit.click();
	
}
}
