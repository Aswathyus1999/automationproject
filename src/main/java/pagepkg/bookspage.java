package pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class bookspage {
	WebDriver driver;
	@FindBy(xpath="/html/body/div[6]/div/nav/div[2]/div[5]/a")
	WebElement bookclick;
	@FindBy(xpath= "//button[contains(text(), 'Add to cart')]")
	List<WebElement>addtocart;
	
	public bookspage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void books() throws InterruptedException
	{
		Thread.sleep(20000);

		bookclick.click();
		for(WebElement items:addtocart)
			
		{
			Thread.sleep(2000);
			items.click();
			
		}
	}
	
	
}
