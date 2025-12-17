package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class ResetPasswordPage extends BasePage{

	public ResetPasswordPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id="un")
	WebElement username; 
	
	@FindBy(id="continue")
	WebElement continuebutton; 
	
	@FindBy(id="header")
	WebElement header; 
	
	public void enterUsername(String name) {
		username.sendKeys(name);
	}
	
	public void clickContinue() {
		continuebutton.click();	
	}
	
	public String validateEmailSent() {
		return header.getText();
	}
}
