package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class ContactsDetailsPage extends BasePage {

	public ContactsDetailsPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement pagedesc;
	
	@FindBy(id="con2_ileinner")
	WebElement verifycontactname;
	
	@FindBy(xpath="//div[@id='con4_ileinner']/a")
	WebElement verifyaccountname;
	
	public String validateNewContactPage() {
		return pagedesc.getText();
	}
	
	public String validateContactName() {
		return verifycontactname.getText();
	}
	
	public String validateAccountName() {
		return verifyaccountname.getText();
	}

}
