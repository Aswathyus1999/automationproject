package pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class shopping {
WebDriver driver;
@FindBy(xpath="//*[@id=\"topcartlink\"]/a/span[1]")
WebElement cartclick;
@FindBy(xpath="//*[@id=\"shopping-cart-form\"]/div[1]/table/tbody/tr[2]/td[7]")
WebElement recur;
@FindBy(id="termsofservice")
WebElement tick;
@FindBy(id="checkout")
WebElement check;
@FindBy(id="BillingNewAddress_CountryId")
WebElement country;
@FindBy(id="BillingNewAddress_City")
WebElement city;
@FindBy(id="BillingNewAddress_Address1")
WebElement address;
@FindBy(id="BillingNewAddress_ZipPostalCode")
WebElement postcode;
@FindBy(id="BillingNewAddress_PhoneNumber")
WebElement PhoneNumber;
@FindBy(id="BillingNewAddress_FaxNumber")
WebElement fax;
@FindBy(name="save")
WebElement continus;
@FindBy(id="shippingoption_0")
WebElement Shipp;
@FindBy(xpath="//*[@id=\"shipping-method-buttons-container\"]/button")
WebElement con2;
@FindBy(id="paymentmethod_0")
WebElement money;
@FindBy(xpath="//*[@id=\"payment-method-buttons-container\"]/button")
WebElement con3;
@FindBy(xpath="//*[@id=\"payment-info-buttons-container\"]/button")
WebElement moneyorderusa;

//*[@id="confirm-order-buttons-container"]/button
@FindBy(xpath="//*[@id=\"confirm-order-buttons-container\"]/button")
WebElement confirm;
@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div/div[2]/button")
WebElement continuebacktoshop;
@FindBy(xpath="/html/body/div[6]/div/nav/div[2]/div[5]/a")
WebElement bookclick;
@FindBy(xpath= "//button[contains(text(), 'Add to cart')]")
List<WebElement>addtocart;






@FindBy(name="save")
WebElement noaddchange;
@FindBy(id="shippingoption_1")
WebElement nxtairreorder;
@FindBy(xpath="//*[@id=\"shipping-method-buttons-container\"]/button")
WebElement continuereorder;
@FindBy(id="paymentmethod_1")
WebElement money2;
@FindBy(xpath="//*[@id=\"payment-method-buttons-container\"]/button")
WebElement continuecard;
@FindBy(id="CardholderName")
WebElement name;
@FindBy(id="CardNumber")
WebElement num;
@FindBy(id="CardCode")
WebElement code;

@FindBy(id="ExpireMonth")
WebElement expmonth;
@FindBy(id="ExpireYear")
WebElement expyr;
@FindBy(xpath="//*[@id=\"payment-info-buttons-container\"]/button")
WebElement concard;
@FindBy(xpath="//*[@id=\"confirm-order-buttons-container\"]/button")
WebElement confirm2;
@FindBy(xpath="//*[@id=\"shipping-method-buttons-container\"]/button")
WebElement con2groun;

public shopping(WebDriver driver) {
	// TODO Auto-generated constructor stub
	this.driver=driver;
	PageFactory.initElements(driver, this);
}


public void addshopingitems(String cities,String add,String post,String ph,String fa,String na,String nu,String co) throws InterruptedException
{
	Thread.sleep(9000);
	cartclick.click();
	Thread.sleep(20000);
recur.click();
Thread.sleep(2000);

tick.click();
check.click();
Thread.sleep(2000);

city.sendKeys(cities);
Thread.sleep(2000);
Select cou = new Select(country);
cou.selectByVisibleText("Albania");
address.sendKeys(add);
postcode.sendKeys(post);
PhoneNumber.sendKeys(ph);
fax.sendKeys(fa);
continus.click();

Thread.sleep(10000);
con2.click();
Thread.sleep(10000);

con3.click();
Thread.sleep(50000);

moneyorderusa.click();
Thread.sleep(900);

confirm.click();
Thread.sleep(1000);
continuebacktoshop.click();

Thread.sleep(1000);

bookclick.click();
for(WebElement items:addtocart)
	
{
	Thread.sleep(1000);
	items.click();
	
}
Thread.sleep(20000);
cartclick.click();

Thread.sleep(2000);
//recur.click();
tick.click();
check.click();
noaddchange.click();
Thread.sleep(1000);
con2groun.click();
Thread.sleep(1000);

money2.click();
Thread.sleep(1000);
continuecard.click();
Thread.sleep(1000);
name.sendKeys(na);
Thread.sleep(1000);

num.sendKeys(nu);
Thread.sleep(1000);

code.sendKeys(co);
Thread.sleep(1000);
Select mn = new Select(expmonth);
mn.selectByVisibleText("12");
Thread.sleep(20000);


concard.click();
Thread.sleep(1000);

confirm2.click();

}

}
