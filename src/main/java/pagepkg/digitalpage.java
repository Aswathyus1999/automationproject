package pagepkg;




import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class digitalpage {
	WebDriver driver;
	@FindBy(xpath="/html/body/div[6]/div/nav/div[2]/div[4]/a")
	WebElement digital;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[1]/article/div[2]/div[3]/div[2]/button[1]")
	WebElement london;
	@FindBy(id="add-to-cart-button-46")
	WebElement lonadd;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[2]/article/div[2]/div[3]/div[2]/button[1]")
	WebElement nnightvision;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[3]/article/div[2]/div[3]/div[2]/button[1]")
	WebElement sceince;
	@FindBy(id="add-to-cart-button-47")
	WebElement scienceadd;
	
	public digitalpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void additems() throws InterruptedException
	{
		
		Thread.sleep(50000);

		digital.click();
		london.click();
		Thread.sleep(5000);
		lonadd.click();
		driver.navigate().back();
		nnightvision.click();
		Thread.sleep(1000);

		sceince.click();
		Thread.sleep(5000);

		scienceadd.click();
		driver.navigate().back();
		
		}
	}

