package pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class otherspage {
	WebDriver driver;
	@FindBy(xpath="/html/body/div[6]/div/nav/div[2]/div[2]/div[1]/a")
	WebElement electronicsclick;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/div[3]/div/h2/a")
	WebElement othersclick;
	@FindBy(xpath="//button[text()=\"Add to cart\"]")
	List<WebElement>cartbutton;
	
	
	public otherspage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
				
	}


	public void addothers() throws InterruptedException
	{
		Thread.sleep(10000);
		electronicsclick.click();
		othersclick.click();
		for(WebElement items:cartbutton)
		{
			Thread.sleep(2000);
			items.click();
			
		}
	}
	
	
	
	
}
