package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import training.base.BasePage;

public class AccountsCreateOrEditViewPage extends BasePage {

	public AccountsCreateOrEditViewPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement pagedesc;
	
	@FindBy(id="fname")
	WebElement viewname;

	@FindBy(id="devname")
	WebElement viewuniqname;
	
	@FindBy(id="fcol1")
	WebElement filterfield;
	
	@FindBy(id="fop1")
	WebElement filterop;
	
	@FindBy(id="fval1")
	WebElement filterval;
	
	@FindBy(id="colselector_select_0")
	WebElement availablefields;
	
	@FindBy(id="colselector_select_0_right")
	WebElement addbutton;
	
	@FindBy(name="save")
	WebElement savebutton;
	
	public void enterViewName(String name) {
		viewname.clear();
		viewname.sendKeys(name);
	}
	
	public void enterViewUniqName(String uniqname) {
		viewuniqname.click();
		viewuniqname.clear();
		viewuniqname.sendKeys(uniqname);
	}
	
	public void selectFilterField(String field) {
		Select fielddropdowm = new Select(filterfield);
		fielddropdowm.selectByVisibleText(field);
	}
	
	public void selectFilterOperator(String operator) {
		Select operatordropdown = new Select(filterop);
		operatordropdown.selectByVisibleText(operator);
	}
	
	public void enterFilterValue(String val) {
		filterval.sendKeys(val);
	}
	
	public void selectAvailableField(String fieldtodisplay) {
		Select availablefieldsdropdown = new Select(availablefields);
		for(WebElement option : availablefieldsdropdown.getOptions()) {
			if(option.getText().equals(fieldtodisplay)) {
				availablefieldsdropdown.selectByVisibleText(fieldtodisplay);
				break;
			}	
		}
	}
	
	public void clickAddButton() {
		addbutton.click();
	}
	
	public void clickSaveButton() {
		savebutton.click();
	}
	
	public String validateDisplayedPage() {
		return pagedesc.getText();
	}
	
}
