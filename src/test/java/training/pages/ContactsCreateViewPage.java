package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class ContactsCreateViewPage extends BasePage {

	public ContactsCreateViewPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id="fname")
	WebElement viewname;

	@FindBy(id="devname")
	WebElement viewuniqname;
	
	@FindBy(name="save")
	WebElement savebutton;
	
	@FindBy(name="cancel")
	WebElement cancelbutton;
	
	@FindBy(xpath="//input[@id='fname']/following-sibling::div")
	WebElement errormsg;
	
	public void enterViewName(String name) {
		viewname.sendKeys(name);
	}
	
	public void enterViewUniqName(String uniqname) {
		viewuniqname.click();
		viewuniqname.clear();
		viewuniqname.sendKeys(uniqname);
	}
	
	public void clickSaveButton() {
		savebutton.click();
	}
	
	public String validateErrorMsg() {
		return errormsg.getText();
	}
	
	public void clickCancelButton() {
		cancelbutton.click();
	}
	
}
