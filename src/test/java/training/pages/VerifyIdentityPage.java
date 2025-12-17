package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class VerifyIdentityPage extends BasePage{

	public VerifyIdentityPage(WebDriver driver){
		super(driver);
	}
	
	@FindBy(id="emc")
	WebElement code;
	
	@FindBy(id="save")
	WebElement verify;
	
	public void enterVerificationCode() {
		
		code.click();
		try {
			Thread.sleep(20000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void clickVerify() {
		verify.click();
	}
}
