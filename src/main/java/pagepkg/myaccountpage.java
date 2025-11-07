package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class myaccountpage {
	WebDriver driver;
	@FindBy(xpath="/html/body/div[6]/header/div[1]/div[2]/div[1]/ul/li[1]/a")
	WebElement clickmyaccnt;
	@FindBy(xpath="//*[@id=\"main\"]/div/aside/section/div/ul/li[2]/a")
	WebElement address;
	@FindBy(xpath="//*[@id=\"main\"]/div/aside/section/div/ul/li[3]/a")
	WebElement order;
	@FindBy(xpath="//*[@id=\"main\"]/div/aside/section/div/ul/li[5]/a")
	WebElement download;
	@FindBy(xpath="//*[@id=\"main\"]/div/aside/section/div/ul/li[6]/a")
	WebElement backstock;
	@FindBy(xpath="//*[@id=\"main\"]/div/aside/section/div/ul/li[7]/a")
	WebElement rewards;
	@FindBy(xpath="//*[@id=\"main\"]/div/aside/section/div/ul/li[8]/a")
	WebElement passwordclick;
	@FindBy(id="OldPassword")
	WebElement oldp;
	@FindBy(id="NewPassword")
	WebElement newp;
	
	@FindBy(id="ConfirmNewPassword")
	WebElement confp;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/form/section[2]/button")
	WebElement review;
	@FindBy(name="NewsLetterEmail")
	WebElement news;
	
	@FindBy(id="newsletter-subscribe-button")
	WebElement subscribe;
	
	public myaccountpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void accounts(String op,String np,String cp,String neemail) throws InterruptedException
	{
		Thread.sleep(1000);
		clickmyaccnt.click();
		address.click();
		order.click();
		download.click();
		Thread.sleep(5000);

		backstock.click();
		rewards.click();
		passwordclick.click();
		oldp.sendKeys(op);
		newp.sendKeys(np);
		confp.sendKeys(cp);
		review.click();
		Thread.sleep(5000);

		news.sendKeys(neemail);
		subscribe.click();
	}
}
