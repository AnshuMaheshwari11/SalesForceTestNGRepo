package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class ContactsEditPage extends BasePage {

	public ContactsEditPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement pagedesc;
	
	@FindBy(id="name_lastcon2")
	WebElement contactslastname;
	
	@FindBy(id="con4")
	WebElement accountname;
	
	@FindBy(name="save")
	WebElement save;
	
	public void enterLastName(String lastname) {
		contactslastname.sendKeys(lastname);
	}
	
	public void enterAccountName(String accname) {
		accountname.sendKeys(accname);
	}
	
	public void clickSave() {
		save.click();
	}
	
	public String validateContactsEditPage() {
		return pagedesc.getText();
	}
	
	
	

}
