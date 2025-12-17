package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class OptyStuckReportPage extends BasePage {

	public OptyStuckReportPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//h1[@class='noSecondHeader pageType']")
	WebElement verifypage;
	
	public String validatestuckoptyReportPage() {
		return verifypage.getText();
	}

}
