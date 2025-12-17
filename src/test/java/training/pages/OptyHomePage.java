package training.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import training.base.BasePage;

public class OptyHomePage extends BasePage {

	public OptyHomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(className="pageType")
	WebElement pagetype;

	@FindBy(id="fcf")
	WebElement optydropdown;
	
	@FindBy(xpath="//select[@id='fcf']/option")
	List<WebElement> optymenuitems;
	
	@FindBy(xpath="//input[@name='new']")
	WebElement newoptybutton;
	
	@FindBy(xpath="//a[text()='Opportunity Pipeline']")
	WebElement optypipelinelink;

	@FindBy(xpath="//a[text()='Stuck Opportunities']")
	WebElement stuckoptylink;

	@FindBy(id="quarter_q")
	WebElement interval;
	
	@FindBy(id="open")
	WebElement include;
	
	@FindBy(xpath="//input[@value='Run Report']")
	WebElement run;
	
	public void clickOptyDropdown() {
		optydropdown.click();
	}
	
	public void clickNewOptyButton() {
		newoptybutton.click();
	}
	
	public void clickOptypipilineLink() {
		optypipelinelink.click();
	}
	
	public void clickStuckOptyLink() {
		stuckoptylink.click();
	}
	
	public void selectInterval(String intervalstr) {
		Select intervaloption = new Select(interval);
		for(WebElement option : intervaloption.getOptions()) {
			if(option.getText().equalsIgnoreCase(intervalstr)) {
				intervaloption.selectByVisibleText(option.getText());
				break;
			}
		}
	}
	
	public void selectInclude(String includestr) {
		Select includeoption = new Select(include);
		for(WebElement option : includeoption.getOptions()) {
			if(option.getText().equalsIgnoreCase(includestr)) {
				includeoption.selectByVisibleText(option.getText());
				System.out.println("selectInclude: " + option.getText());
				break;
			}
		}
	}
	
	public void clickRunReport() {
		run.click();
	}
	
	public String validateOppurtunityPage() {
		return pagetype.getText();
	}
	
	public boolean validateOptyDropDown() {
		return optydropdown.isDisplayed();
	}
	
	public String[] validateOptyDropDownMenu() {
		String[] items = new String[optymenuitems.size()];
		for(int i = 0; i<optymenuitems.size(); i++) {
			items[i] = optymenuitems.get(i).getText();
		}
		return items;
	}

}
