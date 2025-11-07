package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class giftpage {
WebDriver driver;
@FindBy(xpath="/html/body/div[6]/div/nav/div[2]/div[7]/a")
WebElement gift;
@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[2]/article/div[2]/div[3]/div[2]/button[1]")
WebElement virtual;
@FindBy(id="giftcard_42_RecipientName")
WebElement recepi;
@FindBy(id="giftcard_42_RecipientEmail")
WebElement Email;
@FindBy(id="giftcard_42_SenderName")
WebElement SenderName;
@FindBy(id="giftcard_42_SenderEmail")
WebElement SenderEmail;
@FindBy(id="giftcard_42_Message")
WebElement message;
@FindBy(id="add-to-cart-button-42")
WebElement addcrt;
  @FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[3]/article/div[2]/div[3]/div[2]/button[1]")
		  WebElement physical;
  @FindBy(id="giftcard_43_RecipientName")
  WebElement rpname;
  @FindBy(id="giftcard_43_SenderName")
  WebElement s1name;
  
  @FindBy(id="giftcard_43_Message")
  WebElement giftmsg;
  @FindBy(id="add-to-cart-button-43")
  WebElement phyadd;
  
  @FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[1]/article/div[2]/div[3]/div[2]/button[1]") 
  WebElement greencrd;
  @FindBy(id="giftcard_44_RecipientName")
  WebElement grname;
  @FindBy(id="giftcard_44_SenderName")
  WebElement gsname;
  @FindBy(id="giftcard_44_Message")
  WebElement gmsg;
  @FindBy(id="add-to-cart-button-44")
  WebElement gadd;
  



public giftpage(WebDriver driver) {
	// TODO Auto-generated constructor stub
	this.driver= driver;
			PageFactory.initElements(driver, this);
}




public void onlygifts(String rname,String rmail,String sname, String smail,String mess,String rrname,String ssname,String mmessa,String gname,String gsnames,String gmsgs) throws InterruptedException
{
	
	Thread.sleep(20000);

	gift.click();
	virtual.click();
	Thread.sleep(2000);

	recepi.sendKeys(rname);
	Email.sendKeys(rmail);
	SenderName.sendKeys(sname);
	SenderEmail.sendKeys(smail);
	message.sendKeys(mess);
	addcrt.click();
	driver.navigate().back();
	physical.click();
	Thread.sleep(2000);
	rpname.sendKeys(rrname);
	s1name.sendKeys(ssname);
	giftmsg.sendKeys(mmessa);
	phyadd.click();
	driver.navigate().back();
	Thread.sleep(800);
	greencrd.click();
	Thread.sleep(600);
	grname.sendKeys(gname);
	Thread.sleep(600);

	gsname.sendKeys(gsnames);
	gmsg.sendKeys(gmsgs);
	gadd.click();
	driver.navigate().back();

}



}
