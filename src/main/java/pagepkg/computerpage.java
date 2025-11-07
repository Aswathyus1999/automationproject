package pagepkg;

import java.util.List;


import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class computerpage {
	WebDriver driver;
	

	    
	    public computerpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
	    	this.driver= driver;
	    	PageFactory.initElements(driver, this);
	}

	    @FindBy(xpath = "//a[text()='Computers']")
	    WebElement computersMenu;

	    
	    @FindBy(xpath = "//div[@class='sub-category-item']/h2/a[contains(text(),'Desktops')]")
	    WebElement desktopLink;

	   
	    @FindBy(xpath = "//h2[@class='product-title']/a")
	    List<WebElement> desktopProducts;

	  
	    @FindBy(xpath = "//button[contains(text(),'Add to cart')]")
	    List<WebElement> addToCartButtons;

	
	    @FindBy(id = "product_attribute_1")
	    WebElement processorDropdown;

	    @FindBy(id = "product_attribute_2")
	    WebElement ramDropdown;

	    @FindBy(id = "product_attribute_3_7")
	    WebElement hdd400GB;

	    @FindBy(id = "product_attribute_4_9")
	    WebElement osVistaPremium;

	    @FindBy(id = "product_attribute_5_10")
	    WebElement softwareMicrosoftOffice;

	    @FindBy(id = "product_attribute_5_11")
	    WebElement softwareAcrobatReader;

	    @FindBy(id = "product_attribute_5_12")
	    WebElement softwareTotalCommander;

	    @FindBy(id = "add-to-cart-button-1")
	    WebElement addToCartButton;

	    
	    
		 
		 
		 
		 
		
		

 
	 

	    public void openComputersSection() throws InterruptedException {
	    	
	        computersMenu.click();
	    }

	    public void openDesktopsSection() {
	        desktopLink.click();
	    }

	   
	    public void addBuildYourComputerProduct() throws InterruptedException {
	     
	        for (WebElement product : desktopProducts) {
	            if (product.getText().equalsIgnoreCase("Build your own computer")) {
	                product.click();
	                break;
	            }
	        }

	       
	        Select cpu = new Select(processorDropdown);
	        cpu.selectByVisibleText("2.5 GHz Intel Pentium Dual-Core E2200 [+$15.00]");

	        Select ram = new Select(ramDropdown);
	        ram.selectByVisibleText("8GB [+$60.00]");

	        hdd400GB.click();
	        osVistaPremium.click();
	        softwareMicrosoftOffice.click();
	        softwareAcrobatReader.click();
	        softwareTotalCommander.click();

	      
	        addToCartButton.click();
	        Thread.sleep(2000);
	       
	        driver.navigate().back(); // return to desktop list
	        Thread.sleep(2000);
	    }

	    
	    public void addAllDesktopProducts() throws InterruptedException {
	        for (int i = 0; i < desktopProducts.size(); i++) {
	            String productName = desktopProducts.get(i).getText();

	            
	        
	            if (productName.equalsIgnoreCase("Build your own computer")) {
	                continue;
	            }

	          
	            List<WebElement> buttons = driver.findElements(By.xpath("//button[contains(text(),'Add to cart')]"));
	            buttons.get(i).click();

	            Thread.sleep(1500); // wait for message
	            System.out.println("✅ Added product: " + productName);
	            
	            
	            
	        }
	    }
	    
	    
	    
	   
	    }

	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    

		