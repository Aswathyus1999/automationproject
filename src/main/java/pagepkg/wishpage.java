package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class wishpage {
	WebDriver driver;
	@FindBy(xpath="/html/body/div[6]/div/nav/div[2]/div[5]/a")
	WebElement bookclick;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[1]/article/div[2]/div[3]/div[2]/button[3]")
WebElement wishadd;
	@FindBy(xpath="/html/body/div[6]/header/div[1]/div[2]/div[1]/ul/li[3]/a/span[1]")
WebElement clickwish;
	@FindBy(xpath="//*[@id=\"wishlist-form\"]/div[2]/button[3]")
WebElement clickemail;
@FindBy(id="FriendEmail")
WebElement frndmail;
@FindBy(id="PersonalMessage")
WebElement msg;
@FindBy(name="send-email")
WebElement snd;

public wishpage(WebDriver driver) {
	// TODO Auto-generated constructor stub
	this.driver=driver;
	PageFactory.initElements(driver, this);
}

public void wishing(String fm, String ms) throws InterruptedException
{
	Thread.sleep(9000);

	bookclick.click();
	Thread.sleep(9000);
	wishadd.click();
	Thread.sleep(9000);

	clickwish.click();
	clickemail.click();
	Thread.sleep(900);

	frndmail.sendKeys(fm);
	msg.sendKeys(ms);
	snd.click();
}









}
