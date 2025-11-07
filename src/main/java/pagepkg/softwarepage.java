package pagepkg;

import java.time.Duration;

import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class softwarepage {
	WebDriver driver;
	 @FindBy(xpath="//*[contains(text(),'Computers') and self::a]")
	 WebElement compclick;
	 
	 @FindBy(xpath="//*[@id=\"main\"]/div/div[3]/div/div[2]/div[1]/div/div[3]/div/div/a/img")
	 WebElement softwareopt;
	  
	 @FindBy(xpath="//button[text()=\"Add to cart\"]")
		List<WebElement>cartbutton;
	 
	 public softwarepage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		 this.driver=driver;
			PageFactory.initElements(driver, this);
	}

	 public void addsoftwareproducts() throws InterruptedException
	 {
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        // ✅ Ensure we’re on the homepage where the menu exists
	        driver.get("https://demo.nopcommerce.com"); // replace with your URL

	        // ✅ Wait for menu to appear
	        wait.until(ExpectedConditions.presenceOfElementLocated(
	            By.xpath("//*[contains(text(),'Computers') and self::a]")));

	        // ✅ Scroll and click menu using JS
	        js.executeScript("arguments[0].scrollIntoView(true);", compclick);
	        js.executeScript("arguments[0].click();", compclick);

	        // ✅ Wait for Software option to be clickable
	        wait.until(ExpectedConditions.elementToBeClickable(softwareopt));
	        js.executeScript("arguments[0].click();", softwareopt);

	        // ✅ Add to cart buttons
	        for (WebElement item : cartbutton) {
	            wait.until(ExpectedConditions.elementToBeClickable(item));
	            js.executeScript("arguments[0].click();", item);
	            Thread.sleep(500);
	        }
	    }
	}