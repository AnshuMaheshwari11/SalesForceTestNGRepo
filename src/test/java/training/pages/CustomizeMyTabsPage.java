package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import training.base.BasePage;

public class CustomizeMyTabsPage extends BasePage{

	public CustomizeMyTabsPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id="p4")
	WebElement customappdropdown;
	
	@FindBy(id="duel_select_0")
	WebElement availabletabsdropdown;
	
	
	@FindBy(id="duel_select_0_right")
	WebElement addbutton;
	
	@FindBy(id="duel_select_1")
	WebElement selectedtabsdropdown;
	
	@FindBy(id="duel_select_0_left")
	WebElement removebutton;
	
	@FindBy(name="save")
	WebElement savebutton;
	
	public void selectCustomAppDropDown(String customapp) {
		Select appoptions = new Select(customappdropdown);
		for(WebElement option : appoptions.getOptions()) {
			if(option.getText().equalsIgnoreCase(customapp)) {
				appoptions.selectByVisibleText(option.getText());
				break;
			}
		}
	}
	
	public void selectFromAvailabletabs(String tabtoselect) {
		Select availableoptions = new Select(availabletabsdropdown);
		for(WebElement option : availableoptions.getOptions()) {
			if(option.getText().equalsIgnoreCase(tabtoselect)) {
				availableoptions.selectByVisibleText(option.getText());
				break;
			}
		}
	}
	
	public void selectTabToRemove(String tabtoremove) {
		Select selectedoptions = new Select(selectedtabsdropdown);
		for(WebElement option : selectedoptions.getOptions()) {
			if(option.getText().equalsIgnoreCase(tabtoremove)) {
				selectedoptions.selectByVisibleText(option.getText());
				break;
			}
		}
	}
	public void clickAddButton() {
		addbutton.click();
	}
	
	public void clickRemoveButton() {
		removebutton.click();
	}
	
	public void clickSaveButton() {
		savebutton.click();
	}
	
	public boolean validateNewTabAdded(String addedtab) {
		Select options = new Select(selectedtabsdropdown);
		for(WebElement option : options.getOptions()) {
			if(option.getText().equals(addedtab))
				return true;
		}
		return false;
	}
	
	public boolean validateTabRemovedFromSelectedTabs(String removedtab) {
		Select options = new Select(availabletabsdropdown);
		for(WebElement option : options.getOptions()) {
			if(option.getText().equals(removedtab))
				return true;
		}
		return false;
	}
}
