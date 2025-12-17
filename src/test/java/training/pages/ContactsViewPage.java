package training.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import training.base.BasePage;

public class ContactsViewPage extends BasePage {

	public ContactsViewPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(name="fcf")
	WebElement contactsdropdown;
	
	@FindBy(className="x-grid3-row-table")
	List<WebElement> contactslist;
	
	public String validateView() {
		Select dropdownmenu = new Select(contactsdropdown);
		return dropdownmenu.getFirstSelectedOption().getText();
	}
	
	public boolean validateRecentContacts() {
		if (!contactslist.isEmpty()) 
			return true;
		else
			return false;
	}
}
