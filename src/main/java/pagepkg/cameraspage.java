package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class cameraspage {
WebDriver driver;
@FindBy(xpath="/html/body/div[6]/div/nav/div[2]/div[2]/div[1]/a") 
WebElement electronicsclick;
@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/div[1]/div/div/a/img")
WebElement camera;
@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[1]/article/div[2]/div[3]/div[2]/button[1]")
WebElement appleicam;
@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[2]/article/div[2]/div[3]/div[2]/button[1]")
WebElement leica;

@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[3]/article/div[2]/div[3]/div[2]/button[1]")
WebElement nikon;
@FindBy(id="add-to-cart-button-14")
WebElement nikadd;
@FindBy(id="add-to-cart-button-15")
WebElement nik2;




@FindBy(id="products-orderby")
WebElement sortDropdown;


public cameraspage(WebDriver driver) {
	// TODO Auto-generated constructor stub
	 this.driver=driver;
	 PageFactory.initElements(driver, this);
}





public void camproducts() throws InterruptedException
{
	Thread.sleep(4000);
	electronicsclick.click();
	camera.click();
	Thread.sleep(1000);

	

	nikon.click();

	Thread.sleep(2000);
	nikadd.click();
	Thread.sleep(900);
	nik2.click();
	Thread.sleep(900);
	driver.navigate().back();
	appleicam.click();

	Thread.sleep(1000);

	leica.click();
	Thread.sleep(500);

	
	
}
public void selectSortingOption(String optionText) throws InterruptedException {
    Select dropdown = new Select(sortDropdown);
    dropdown.selectByVisibleText(optionText);
    Thread.sleep(1500); // allow page to reload with sorted products
    System.out.println("📊 Sorted camera products by: " + optionText);
}
}
