package training.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import training.base.BasePage;

public class ContactsHomePage extends BasePage {

	public ContactsHomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(className="pageType")
	WebElement pagetype;

	@FindBy(name="new")
	WebElement newbutton;
	
	@FindBy(xpath="//a[text()='Create New View']")
	WebElement createnewviewlink;
	
	@FindBy(id="hotlist_mode")
	WebElement recentmode;
	
	@FindBy(xpath="//table[@class='list']/tbody/tr/th/a")
	List<WebElement> recentcontacts;
	
	@FindBy(id="fcf")
	WebElement contactsviewdropdown;
	
	@FindBy(xpath="//select[@id='fcf']/option")
	List<WebElement> contactsviewmenuitems;
	
	@FindBy(name="go")
	WebElement gobutton;
	
	public void clickNewButton() {
		newbutton.click();
	}
	
	public void clickCreateNewViewLink() {
		createnewviewlink.click();
	}
	
	public void selectMode(String mode) {
		Select recentmodeoption = new Select(recentmode);
		recentmodeoption.selectByVisibleText(mode);
	}
	
	public void selectContact(String contactname) {
		for(WebElement contact : recentcontacts){
			if(contact.getText().equals(contactname)) {
				contact.click();
				break;
			}
		}
	}
	
	public void clickContactsDropdown() {
		contactsviewdropdown.click();
	}
	
	public void selectContactsView(String viewname) {
		Select dropdownmenu = new Select(contactsviewdropdown);
		if(dropdownmenu.getFirstSelectedOption().getText().equals(viewname))
			gobutton.click();
		else
			dropdownmenu.selectByVisibleText(viewname);
	}
	
	public void clickGoButton() {
		gobutton.click();
	}
	public String validateContactsPage() {
		return pagetype.getText();
	}
	
	public boolean validateContactsDropDown() {
		return contactsviewdropdown.isDisplayed();
	}
	
	public boolean validateRecentContacts() {
		if (!recentcontacts.isEmpty()) 
			return true;
		else
			return false;
	}
	
	public boolean validateCreateViewCancelled(String viewname) {
		
			Select dropdownmenu = new Select(contactsviewdropdown);
			if(!dropdownmenu.getFirstSelectedOption().getText().equals(viewname))
				return true;
			else
				return false;
		}
	
}
