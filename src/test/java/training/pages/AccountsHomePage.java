package training.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import training.base.BasePage;

public class AccountsHomePage extends BasePage {

	public AccountsHomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(className="pageType")
	WebElement pagetype;

	@FindBy(name="new")
	WebElement newbutton;
	
	@FindBy(xpath="//a[text()='Create New View']")
	WebElement createnewviewlink;
	
	@FindBy(xpath="//a[text()='Edit']")
	WebElement editlink;
	
	@FindBy(id="fcf")
	WebElement accountsviewdropdown;
	
	@FindBy(xpath="//select[@id='fcf']/option")
	List<WebElement> accountsviewmenuitems;
	
	@FindBy(name="go")
	WebElement gobutton;
	
	@FindBy(xpath="//a[text()='Accounts with last activity > 30 days']")
	WebElement accountreportlink;
	
	@FindBy(xpath="//a[text()='Merge Accounts']")
	WebElement mergeaccountslink;
	
	@FindBy(xpath="//table[@class='list']/tbody/tr[2]/th/a")
	WebElement mergeaccountname;
	
	
	public void clickNewButton() {
		newbutton.click();
	}
	
	public void clickCreateNewViewLink() {
		createnewviewlink.click();
	}
	
	public void clickAccountsDropdown() {
		accountsviewdropdown.click();
	}
	
	public void selectAccountsView(String viewname) {
		Select dropdownmenu = new Select(accountsviewdropdown);
		if(dropdownmenu.getFirstSelectedOption().getText().equals(viewname))
			gobutton.click();
		else
			dropdownmenu.selectByVisibleText(viewname);
	}
	
	public void clickEditLink() {
		editlink.click();
	}
	
	public void clickGoButton() {
		gobutton.click();
	}
	
	public void clickAccountsLastActvityReportLink() {
		accountreportlink.click();
	}
	
	public void clickMergeAccountsLink() {
		mergeaccountslink.click();
	}
	
	public String validateAccountsPage() {
		return pagetype.getText();
	}
	
	public boolean validateAccountsDropDown() {
		return accountsviewdropdown.isDisplayed();
	}
	
	public String validateMergeAccountName() {
		return mergeaccountname.getText();
	}
}
