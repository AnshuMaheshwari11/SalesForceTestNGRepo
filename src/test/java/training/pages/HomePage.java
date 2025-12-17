package training.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id="userNavButton")
	WebElement usermenu;
	
	@FindBy(id="userNavLabel")
	WebElement usermenulabel;
	
	@FindBy(xpath="//div[@id='userNav-menuItems']/a")
	List<WebElement> usermenuitems;
	
	@FindBy(xpath="//a[text()='My Profile']")
	WebElement myprofile;
	
	@FindBy(xpath="//a[text()='My Settings']")
	WebElement mysettings;
	
	@FindBy(xpath="//a[text()='Developer Console']")
	WebElement developerconsole;
	
	@FindBy(xpath="//a[text()='Logout']")
	WebElement logout;
	
	@FindBy(xpath="//a[@class='brandPrimaryFgr']")
	WebElement selectedtab;
	
	@FindBy(id="tsidButton")
	WebElement appmenu;
	
	@FindBy(xpath="//a[text()='Salesforce Chatter']")
	WebElement salesforcechatterapp;
	
	@FindBy(xpath="//a[text()='Sales']")
	WebElement salesapp;
	
	@FindBy(xpath="//a[text()='Marketing CRM Classic']")
	WebElement marketingapp;
	
	@FindBy(xpath="//ul[@id='tabBar']/li/a")
	List<WebElement> tabbarlist;
	
	@FindBy(xpath="//li[@id='home_Tab']/a")
	WebElement homelink;
	
	@FindBy(xpath="//li[@id='Account_Tab']/a")
	WebElement accountslink;
	
	@FindBy(xpath="//li[@id='Opportunity_Tab']/a")
	WebElement oppurtunitylink;
	
	@FindBy(xpath="//li[@id='Lead_Tab']/a")
	WebElement leadslink;
	
	@FindBy(xpath="//li[@id='Contact_Tab']/a")
	WebElement contactslink;
	
	@FindBy(xpath="//li[@id='AllTab_Tab']/a")
	WebElement plusicon;
	
	@FindBy(xpath="//h1[@class='currentStatusUserName']/a")
	WebElement currentusername;
	
	@FindBy(xpath="//span[@class='pageDescription']/a")
	WebElement currentdate;
	
	public void clickUserMenuLink() {
		waitForElementToLocate(By.id("userNavButton"),10);
		usermenu.click();
	}
	
	public void clickMyProfileLink() {
		myprofile.click();
	}
	
	public void clickMySettingsLink() {
		mysettings.click();
	}
	
	public void clickDeveloperConsoleLink() {
		developerconsole.click();
	}
	
	public void closeDeveloperConsole() {
		
		String parent = driver.getWindowHandle();
		
		for(String windowhndl : driver.getWindowHandles()) {
			if(!windowhndl.equals(parent))
				driver.switchTo().window(windowhndl);
		}
		driver.close();
		driver.switchTo().window(parent);
	}
	
	public void clickLogoutLink() {
		logout.click();
	}
	
	public void clickAppMenuDropDown() {
		appmenu.click();
	}
	
	public void clickSalesForceChatterLink() {
		salesforcechatterapp.click();
	}
	
	public void clickSalesLink() {
		salesapp.click();
	}
	
	public void clickMarketingLink() {
		marketingapp.click();
	}
	
	public void clickHomeLink() {
		homelink.click();
	}
	
	public void clickAccountsLink() {
		accountslink.click();
	}
	
	public void clickOppurtunityLink() {
		oppurtunitylink.click();
	}

	public void clickLeadsLink() {
		waitForElement(leadslink,10);
		leadslink.click();
	}
	
	public void clickContactsLink() {
		waitForElement(contactslink,10);
		contactslink.click();
	}
	
	public void clickplusicon() {
		waitForElement(plusicon,10);
		plusicon.click();
	}
	
	public void clickCurrentUserNameLink() {
		waitForElement(currentusername,10);
		currentusername.click();
	}
	
	public void clickCurrentDateLink() {
		waitForElement(currentdate,10);
		currentdate.click();
	}
	
	public boolean validateUserMenu() {
		return usermenu.isDisplayed();
	}
	
	public String[] validateUserMenuItems() {
		/*
		String[] items = new String[usermenuitems.size()];
		for(int i = 0; i<usermenuitems.size(); i++) {
			items[i] = usermenuitems.get(i).getText();
		}
		*/
		List<String> usermenunames = new ArrayList<>();
		for(WebElement item : usermenuitems)
			usermenunames.add(item.getText());
		
		return usermenunames.toArray(new String[0]);
	}
	
	public String validateDeveloperConsole() {
		
		String parent = driver.getWindowHandle();
		
		for(String windowhndl : driver.getWindowHandles()) {
			if(!windowhndl.equals(parent))
				driver.switchTo().window(windowhndl);
		}
		String title = driver.getTitle();
		driver.switchTo().window(parent);
		return title;
	}
	
	public String validateHomePage() {
		return selectedtab.getText();
	}
	
	public String validateUserMenuLabel() {
		return usermenulabel.getText();
	}
	public boolean validateNewTabAdded(String customapp, String customapptab) {
		clickAppMenuDropDown();
		switch(customapp.toLowerCase()) {
		case "salesforce chatter":
			clickSalesForceChatterLink();
			break;
		case "sales":
			clickSalesLink();
			break;
		case "marketing crm classic":
			clickMarketingLink();
			break;
		}
		for(WebElement tab:tabbarlist) {
			if(tab.getText().equals(customapptab))
				return true;
			}	
		return false;
	}

	public boolean validateTabRemoval(String removedtab) {
		
		for(WebElement tab:tabbarlist) {
			if(tab.getText().equals(removedtab))
				return false;
			}	
		return true;
	}
}

