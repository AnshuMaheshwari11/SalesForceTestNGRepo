package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class OptyDetailsPage extends BasePage {

	public OptyDetailsPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(id="opp3_ileinner")
	WebElement verifyoptyname;
	
	@FindBy(xpath="//div[@id='opp4_ileinner']/a")
	WebElement verifyoptyaccname;
	
	
	public String validateOptyName() {
		return verifyoptyname.getText();
	}
	
	public String validateOptyAccName() {
		return verifyoptyaccname.getText();
	}

}
