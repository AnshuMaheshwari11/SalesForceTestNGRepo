package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import training.base.BasePage;

public class LeadsViewPage extends BasePage {

	public LeadsViewPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(name="fcf")
	WebElement leadsdropdown;
	
	
	public String validateView() {
		Select dropdownmenu = new Select(leadsdropdown);
		return dropdownmenu.getFirstSelectedOption().getText();
	}
	
	
	

}
