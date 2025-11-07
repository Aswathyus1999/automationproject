package pagepkg;



import java.util.concurrent.TimeoutException;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.Select;


public class shoepage {
WebDriver driver;
@FindBy(xpath="/html/body/div[6]/div/nav/div[2]/div[3]/div[1]/a")
WebElement apparelclick;
@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/div[1]/div/h2/a")
WebElement shoe;
@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[1]/article/div[2]/div[3]/div[2]/button[1]")
WebElement adi;
@FindBy(id = "product_attribute_9")
WebElement sizeDropdown;
@FindBy(id="add-to-cart-button-27")
WebElement finaladdtocart;

@FindBy(xpath="//*[@id=\"product_attribute_6\"]")
WebElement size1drop;
@FindBy(id="product_attribute_7")
WebElement col1;
@FindBy(xpath="//*[@id=\"image-squares-8\"]/li[2]/label/span/span")
WebElement print;

@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[2]/article/div[2]/div[3]/div[2]/button[1]")
WebElement nike1;
@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[3]/article/div[2]/div[3]/div[2]/button[1]")
WebElement nike2;

@FindBy(xpath="//*[@id=\"add-to-cart-button-26\"]")
WebElement nikessadd1;


public shoepage(WebDriver driver) {
	// TODO Auto-generated constructor stub
	this.driver=driver;
	PageFactory.initElements(driver, this);
}


public void addsizeandshoes() throws InterruptedException, TimeoutException
{
	Thread.sleep(20000);

	apparelclick.click();
	shoe.click();
	adi.click();
	Thread.sleep(2000);
	Select sizeSelect = new Select(sizeDropdown);
    sizeSelect.selectByVisibleText("9");
    Thread.sleep(1000);
    finaladdtocart.click();
    driver.navigate().back();
   nike1.click();
   Thread.sleep(1000);
   size1drop.click();
   
   Select sizeSelect1 = new Select(size1drop);
   sizeSelect1.selectByVisibleText("9");
   
   col1.click();
   Select col = new Select(col1);
   Thread.sleep(2000);
   col.selectByVisibleText("White/Blue");
   Thread.sleep(2000);
   print.click();
   
   driver.navigate().back();
   Thread.sleep(500);
   nike2.click();
}}