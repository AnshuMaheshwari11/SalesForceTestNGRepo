package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class ShowAllTabsPage extends BasePage {

	public ShowAllTabsPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//h1[@class='noSecondHeader pageType']")
	WebElement verifypage;

	@FindBy(name="customize")
	WebElement customizemytabsbutton;

	
	public String validateAllTabsPage() {
		return verifypage.getText();
	}

	public void clickCustomizeMyTabsButton() {
		customizemytabsbutton.click();
	}
	

}
