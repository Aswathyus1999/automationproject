package pagepkg;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Notebook {
	 WebDriver driver;
	 @FindBy(xpath="//a[text()='Computers']")
	 WebElement compclick;
	 @FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/div[2]/div/h2/a")  
	 WebElement notebookopt;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[1]/article/div[2]/div[3]/div[2]/button[1]")
	WebElement appleclick;
	@FindBy(id="add-to-cart-button-4")
	WebElement appleadd;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[2]/article/div[2]/div[3]/div[2]/button[1]")
	WebElement asus;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[3]/article/div[2]/div[3]/div[2]/button[1]")
	WebElement hp;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[4]/article/div[2]/div[3]/div[2]/button[1]")
	WebElement hp2;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[5]/article/div[2]/div[3]/div[2]/button[1]")
	WebElement lenovo;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[6]/article/div[2]/div[3]/div[2]/button[1]")
	WebElement sam;
	
	 public Notebook(WebDriver driver) {
		// TODO Auto-generated constructor stub
		 this.driver=driver;
		 PageFactory.initElements(driver, this);
	}

	 public void addAllNotebookProducts() throws InterruptedException 
	 {
		 Thread.sleep(20000);
		 compclick.click();
		 Thread.sleep(2000);

		 notebookopt.click();
		 Thread.sleep(9000);

		 appleclick.click();
		 Thread.sleep(9000);
		 appleadd.click();
		 driver.navigate().back();
		 asus.click();
		 hp.click();
		 Thread.sleep(3000);
		 hp2.click();
		 Thread.sleep(1000);
		 lenovo.click();
		 Thread.sleep(1000);
		 sam.click();
	 }}
		