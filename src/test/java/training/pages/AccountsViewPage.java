package training.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import training.base.BasePage;

public class AccountsViewPage extends BasePage {

	public AccountsViewPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(name="fcf")
	WebElement accountssdropdown;
	
	@FindBy(className="x-grid3-row-table")
	List<WebElement> contactslist;
	
	@FindBy(xpath="//tr[@class='x-grid3-hd-row']/td/div")
	List<WebElement> viewcolumns;
	
	@FindBy(xpath="//div[@class='x-grid3-cell-inner x-grid3-col-Name']/a/span")
	List<WebElement> accountnamelist;
	
	public String validateView() {
		Select dropdownmenu = new Select(accountssdropdown);
		return dropdownmenu.getFirstSelectedOption().getText();
	}
	
	public boolean validateViewColumn(String columnname) {
		for(WebElement column : viewcolumns) {
			if(column.getText().equals(columnname))
				return true;
		}
		return false;
	}
	
	public boolean validateViewFilter(String filterval) {
		for(WebElement name : accountnamelist) {
			String actualoutput = name.getText().toLowerCase();
			if(!actualoutput.contains(filterval.toLowerCase())) 
				return false;
		}
		return true;
	}
}
