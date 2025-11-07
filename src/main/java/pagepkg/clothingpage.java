package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class clothingpage {
WebDriver driver;
@FindBy(xpath="/html/body/div[6]/div/nav/div[2]/div[3]/div[1]/a")
WebElement apparel;
@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/div[2]/div/h2/a")
WebElement clothingclick;
@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[1]/article/div[2]/div[3]/div[2]/button[1]")
WebElement tshirtclick;
@FindBy(name="product_attribute_12")
WebElement text;
@FindBy(id="add-to-cart-button-31")
WebElement addshirt;

@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[2]/article/div[2]/div[3]/div[2]/button[1]")
WebElement pant;

@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[3]/article/div[2]/div[3]/div[2]/button[1]")
WebElement shortsleev;
@FindBy(id="product_attribute_11")
WebElement sortsize;
@FindBy(id="add-to-cart-button-29")
WebElement sleevadd;
@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[4]/article/div[2]/div[3]/div[2]/button[1]")
WebElement bigsize;




public clothingpage(WebDriver driver) {
	// TODO Auto-generated constructor stub
	this.driver=driver;
	PageFactory.initElements(driver, this);
}




public void addclothing(String texting) throws InterruptedException
{
	Thread.sleep(30000);

	apparel.click();
	clothingclick.click();
	tshirtclick.click();
	Thread.sleep(3000);
	text.sendKeys(texting);
	Thread.sleep(2000);

	addshirt.click();
	driver.navigate().back();
	pant.click();
	Thread.sleep(9000);
	shortsleev.click();
	Thread.sleep(1000);
	Select size= new Select(sortsize);
	size.selectByVisibleText("Small");
	Thread.sleep(1000);

	sleevadd.click();
	driver.navigate().back();
	bigsize.click();
}
}
