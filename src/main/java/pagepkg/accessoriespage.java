 package pagepkg;


import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class accessoriespage {
	WebDriver driver;
	@FindBy(xpath="/html/body/div[6]/div/nav/div[2]/div[3]/div[1]/a")
	WebElement apparel;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/div[3]/div/h2/a")
	WebElement accessclick;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[1]/article/div[2]/div[3]/div[2]/button[1]")
	WebElement hat;
	@FindBy(name="product_attribute_13")
	WebElement sizedrop;
	@FindBy(id="add-to-cart-button-33")
	WebElement addhat;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[2]/article/div[2]/div[3]/div[2]/button[1]")
	WebElement rayban;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[3]/article/div[2]/div[3]/div[2]/button[1]")	
	WebElement belt;
	
	
	public accessoriespage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}


	public void addaccessories() throws InterruptedException
	{
		apparel.click();
		accessclick.click();
		hat.click();
		Thread.sleep(3000);
		Select size = new Select(sizedrop);
		size.selectByContainsVisibleText("Small");
		Thread.sleep(1000);
		addhat.click();
		driver.navigate().back();
		rayban.click();
		Thread.sleep(1000);

		belt.click();
		
		
	}
	
	
	
	
	
}
