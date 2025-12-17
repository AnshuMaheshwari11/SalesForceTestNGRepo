package training.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class AccountsMergeAccountsPage extends BasePage {

	public AccountsMergeAccountsPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//h1[@class='noSecondHeader pageType']")
	WebElement verifypage;
	
	@FindBy(id="srch")
	WebElement searchtext;
	
	@FindBy(name="srchbutton")
	WebElement findaccountsbutton;
	
	@FindBy(xpath="//tr[@class='headerRow']/th")
	WebElement listheader;
	
	@FindBy(name="cid")
	List<WebElement> accountsidlist;
	
	@FindBy(xpath="//table[@class='list']/tbody/tr[2]/td[1]")
	WebElement firstmergeaccount;
	
	@FindBy(name="goNext")
	WebElement nextbutton;
	
	@FindBy(name="save")
	WebElement savebutton;
	
	public void enterSearchText(String input) {
		searchtext.sendKeys(input);
	}
	
	public void clickFindAccountsButton() {
		findaccountsbutton.click();
	}
	
	public String selectAccountsToMerge() {
		if(!listheader.getText().equals("No records to merge") && accountsidlist.size()!=1) {
			if(accountsidlist.size()>3) {
				accountsidlist.get(0).click();
				accountsidlist.get(1).click();
			}
			else
				accountsidlist.get(2).click();
			
			return firstmergeaccount.getText();
		}
		else
			return("Either one or no account to merge");
	}
	
	public void clickNextButton() {
		nextbutton.click();
	}
	
	public void clickSaveButton() {
		savebutton.click();
	}
	
	public void acceptPopupAlert() {
		driver.switchTo().alert().accept();
	}
	
	public String validateMergePage() {
		return verifypage.getText();
	}
	

}
