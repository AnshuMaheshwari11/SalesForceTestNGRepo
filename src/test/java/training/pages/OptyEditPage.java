package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import training.base.BasePage;

public class OptyEditPage extends BasePage {

	public OptyEditPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement pagedesc;
	
	@FindBy(id="opp3")
	WebElement optyname;
	
	@FindBy(id="opp4")
	WebElement optyaccname;
	
	@FindBy(name="opp6")
	WebElement leadsource;
	
	@FindBy(id="opp9")
	WebElement closedate;
	
	@FindBy(className="calToday")
	WebElement calToday;
	
	@FindBy(name="opp11")
	WebElement stage;
	
	@FindBy(id="opp12")
	WebElement probability;
	
	@FindBy(id="opp17")
	WebElement campaignsrc;
	
	@FindBy(name="save")
	WebElement save;
	
	public void enterOptyName(String name) {
		optyname.sendKeys(name);
	}
	
	public void enterOptyAccName(String accname) {
		optyaccname.sendKeys(accname);
	}
	
	public void selectLeadSource(String leadsourcestr) {
		Select leadsrcoption = new Select(leadsource);
		for(WebElement option : leadsrcoption.getOptions()) {
			if(option.getText().equalsIgnoreCase(leadsourcestr)) {
				leadsrcoption.selectByVisibleText(option.getText());
				break;
			}
		}
	}
	
	public void clickCloseDate() {
		closedate.click();
	}
	
	public void clickToday() {
		calToday.click();
	}
	
	public void selectOptyStage(String stagestr) {
		Select stageoption = new Select(stage);
		for(WebElement option : stageoption.getOptions()) {
			if(option.getText().equalsIgnoreCase(stagestr)) {
				stageoption.selectByVisibleText(option.getText());
				break;
			}
		}
	}
	
	public void enterProbability(String value) {
		probability.clear();
		probability.sendKeys(value);
	}
	
	public void enterCampaignSource(String src) {
		campaignsrc.sendKeys(src);
	}
	
	public void clickSave() {
		save.click();
	}
	public String validateOptyEditPage() {
		return pagedesc.getText();
	}
	
	
	

}
