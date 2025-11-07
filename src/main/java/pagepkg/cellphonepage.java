package pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class cellphonepage {
	WebDriver driver;
	@FindBy(xpath="/html/body/div[6]/div/nav/div[2]/div[2]/div[1]/a")
	WebElement electronicsclick;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/div[2]/div/h2/a")
			WebElement phone;
	@FindBy(xpath="//button[text()=\"Add to cart\"]")
	List<WebElement>cartbutton;
	
	public cellphonepage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void addphones() throws InterruptedException
	{
		
		Thread.sleep(5000);
		electronicsclick.click();
		phone.click();
		
		
		
		for(WebElement items:cartbutton)
		{
			
			Thread.sleep(2000);
			items.click();
			Thread.sleep(500);
		}
		
	}
}
