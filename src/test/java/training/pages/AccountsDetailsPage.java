package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class AccountsDetailsPage extends BasePage {

	public AccountsDetailsPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement pagedesc;
	
	@FindBy(id="acc2_ileinner")
	WebElement verifyaccountname;
	
	@FindBy(id="acc6_ileinner")
	WebElement verifyaccounttype;
	
	@FindBy(id="00Ng5000000HQe2_ileinner")
	WebElement verifycustpriority;
	
	public String validateNewAccountPage() {
		return pagedesc.getText();
	}
	
	public boolean validateAccountName(String expectedaccountname) {
		return verifyaccountname.getText().contains(expectedaccountname);
	}
	
	public String validateAccountType() {
		return verifyaccounttype.getText();
	}

	public String validateCustomerPriority() {
		return verifycustpriority.getText();
	}
}
