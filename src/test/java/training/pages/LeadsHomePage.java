package training.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import training.base.BasePage;

public class LeadsHomePage extends BasePage {

	public LeadsHomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(className="pageType")
	WebElement pagetype;

	@FindBy(id="fcf")
	WebElement leadsdropdown;
	
	@FindBy(xpath="//select[@id='fcf']/option")
	List<WebElement> leadsmenuitems;
	
	@FindBy(name="go")
	WebElement gobutton;
	
	@FindBy(name="new")
	WebElement newbutton;
	
	public void clickLeadsDropdown() {
		leadsdropdown.click();
	}
	
	public void selectLeadsView(String viewname) {
		Select dropdownmenu = new Select(leadsdropdown);
		dropdownmenu.selectByVisibleText(viewname);
	}
	
	public void clickGoButton() {
		gobutton.click();
	}
	
	public void clickNewButton() {
		newbutton.click();
	}
	
	public String validateLeadsPage() {
		return pagetype.getText();
	}
	
	public boolean validateLeadsDropDown() {
		return leadsdropdown.isDisplayed();
	}
	
	public boolean validateLeadsDropDownMenu(String[] expectedviews) {
		List<String> actualLeadsmenu = new ArrayList<>();
		for(WebElement item : leadsmenuitems)
			actualLeadsmenu.add(item.getText());
		
		for(String viewname : expectedviews) {
			if(!actualLeadsmenu.contains(viewname)){
				return false;
			}
		}
		return true;
	}
	
	public String validateDefaultView() {
		Select dropdownmenu = new Select(leadsdropdown);
		return dropdownmenu.getFirstSelectedOption().getText();
	}
	
	
	

}
