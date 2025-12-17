package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class AccountsSavedReportPage extends BasePage {

	public AccountsSavedReportPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//h1[@class='noSecondHeader pageType']")
	WebElement verifypage;
	
	public String validateSavedReportPage() {
		return verifypage.getText();
	}

}
