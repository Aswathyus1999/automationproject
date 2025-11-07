package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class customerservicepage {
WebDriver driver;
@FindBy(xpath="/html/body/div[6]/footer/section[1]/nav/div[2]/div/div[1]/a")
WebElement search;

@FindBy(id="small-searchterms")
WebElement keyword;

@FindBy(xpath="//*[@id=\"small-search-box-form\"]/button")
WebElement searchclick;

@FindBy(xpath="/html/body/div[6]/footer/section[1]/nav/div[2]/div/div[2]/a")
WebElement news;

@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div/article[1]/footer/a")
WebElement details;

@FindBy(id="AddNewComment_CommentTitle")
WebElement title;
@FindBy(id="AddNewComment_CommentText")
WebElement comment;
@FindBy(name="add-comment")
WebElement addcmnt;
@FindBy(xpath="/html/body/div[6]/footer/section[1]/nav/div[2]/div/div[3]/a")
 WebElement blog;
@FindBy(xpath="//*[@id=\"main\"]/div/section/div/div[2]/div/article[1]/div[2]/div[2]/a[2]")
WebElement blogdetail;
@FindBy(id="AddNewComment_CommentText")
WebElement commentblog;
@FindBy(name="add-comment")
WebElement addcmntblog;
@FindBy(xpath="/html/body/div[6]/footer/section[1]/nav/div[2]/div/div[4]/a")
WebElement recent;
@FindBy(xpath="/html/body/div[6]/footer/section[1]/nav/div[2]/div/div[5]/a")
WebElement compared;
@FindBy(xpath="/html/body/div[6]/footer/section[1]/nav/div[2]/div/div[6]/a")
WebElement newelement;
public customerservicepage(WebDriver driver) {
	// TODO Auto-generated constructor stub
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
public void doactivities(String word,String tit, String com,String blogss)
{
	search.click();
	keyword.sendKeys(word);
	searchclick.click();
	news.click();
	details.click();
	title.sendKeys(tit);
	comment.sendKeys(com);
	addcmnt.click();
	blog.click();
	blogdetail.click();
	commentblog.sendKeys(blogss);
	addcmntblog.click();
	recent.click();
	compared.click();
	newelement.click();
}


}
