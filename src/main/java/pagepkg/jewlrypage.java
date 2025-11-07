package pagepkg;

import java.time.Duration;



import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class jewlrypage {
	WebDriver driver;
	@FindBy(xpath="/html/body/div[6]/div/nav/div[2]/div[6]/a")
	
	WebElement jewlpick;
	@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[1]/article/div[2]/div[3]/div[2]/button[1]")
	
	WebElement necklace;
	@FindBy(name="rental_start_date_39")
    WebElement rentalStartDateInput;

    @FindBy(name="rental_end_date_39")
    WebElement rentalEndDateInput;
@FindBy(id="add-to-cart-button-39")
WebElement rent;
@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[2]/article/div[2]/div[3]/div[2]/button[1]")

WebElement bracelet;
@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div[2]/div[2]/div/div/div[3]/article/div[2]/div[3]/div[2]/button[1]")
WebElement ring;



    public jewlrypage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addjewelAndSetDates(String startDate, String endDate) throws InterruptedException {
    	
    	Thread.sleep(20000);
        jewlpick.click();
        
        necklace.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. Set the Start Date
        wait.until(ExpectedConditions.elementToBeClickable(rentalStartDateInput));
        rentalStartDateInput.clear();
        rentalStartDateInput.sendKeys(startDate);
        rentalStartDateInput.sendKeys(Keys.TAB);  // sometimes helpful

        // 2. Set the End Date
        wait.until(ExpectedConditions.elementToBeClickable(rentalEndDateInput));
        rentalEndDateInput.clear();
        rentalEndDateInput.sendKeys(endDate);
        rentalEndDateInput.sendKeys(Keys.TAB);
rent.click();
driver.navigate().back();
bracelet.click();
Thread.sleep(1000);
ring.click();

        // Now proceed with any further actions (e.g., select size or add to cart)
        // ...
    }
}
