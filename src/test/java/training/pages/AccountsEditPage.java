package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import training.base.BasePage;

public class AccountsEditPage extends BasePage {

	public AccountsEditPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement pagedesc;
	
	@FindBy(id="acc2")
	WebElement newaccountname;
	
	@FindBy(id="acc6")
	WebElement accounttype;
	
	@FindBy(id="00Ng5000000HQe2")
	WebElement custpriority;
	
	@FindBy(name="save")
	WebElement save;
	
	public void enterAccountName(String accountname) {
		newaccountname.sendKeys(accountname);
	}
	
	public void selectAccountType(String acctype) {
		Select accounttypedropdown = new Select(accounttype);
		accounttypedropdown.selectByVisibleText(acctype);
	}
	
	public void selectCustomerPriority(String priority) {
		Select prioritydropdown = new Select(custpriority);
		prioritydropdown.selectByVisibleText(priority);
		
	}
	public void clickSave() {
		save.click();
	}
	
	public String validateAccountsEditPage() {
		return pagedesc.getText();
	}
	
	
	

}
