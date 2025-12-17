package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class UserSettingsPage extends BasePage{

	public UserSettingsPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id="PersonalInfo_font")
	WebElement personalsetting;
	
	@FindBy(id="LoginHistory_font")
	WebElement loginhistorylink;
	
	@FindBy(xpath="//a[contains(text(),'Download login history')]")
	WebElement downloadhistorylink;
	
	@FindBy(id="DisplayAndLayout_font")
	WebElement displayandlayoutsetting;
	
	@FindBy(id="CustomizeTabs_font")
	WebElement customizemytabslink;
	
	@FindBy(xpath=("//a[@id='PersonalSetup_font']/span[2]"))
	WebElement mysettingspage;
	
	@FindBy(xpath=("//h1[@class='noSecondHeader pageType']"))
	WebElement loginhistorypage;
	
	public void clickPersonalSetting() {
		personalsetting.click();
	}
	
	public void clickLoginHistoryLink() {
		loginhistorylink.click();
	}
	
	public void clickDownloadHistoryLink() {
		downloadhistorylink.click();
	}

	public void clickDisplayAndLayoutSetting() {
		displayandlayoutsetting.click();
	}
	
	public void clickCustomizeMyTabsLink() {
		customizemytabslink.click();
	}

	public String validateMySettingsPage() {
		return mysettingspage.getText();
	}
	
	public String validateLoginHistoryPage() {
		return loginhistorypage.getText();
	}
	
}
