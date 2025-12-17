package training.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver){
		super(driver);
	}
	
	@FindBy(id="username")
	WebElement username;
	
	@FindBy(id="password")
	WebElement password;
	
	@FindBy(id="Login")
	WebElement loginbutton;
	
	@FindBy(id="rememberUn")
	WebElement rem;
	
	@FindBy(id="forgot_password_link")
	WebElement forgotpwd;
	
	@FindBy(id="error")
	WebElement errormsg;
	
	@FindBy(id="idcard-identity")
	WebElement usernameid;
	
	@FindBy(id="theloginform")
	WebElement loginblock;
	
	
	public void enterUsername(String name) {	
		waitForElement(username, 10);
		username.sendKeys(name);
	}
	
	public void enterPassword(String pwd) {	
		password.sendKeys(pwd);
	}
	
	public void clickLoginButton() {	
		loginbutton.click();
	}
	
	public void checkRememberMeChkbox() {	
		if(!rem.isSelected())
			rem.click();
	}
	
	public void clickForgotPasswordLink() {
		forgotpwd.click();
	}
	
	public String validateLoginError() {
		String actualoutput = errormsg.getText();
		return actualoutput;
	}
	
	public String validateUserName() {
		waitForElementToLocate(By.id("idcard-identity"),10);
		return usernameid.getText();
	}
	
	public boolean validateRememberMeIsChecked() {
		return rem.isSelected();
	}
	
	public boolean validateLoginPage() {
		waitForElementToLocate(By.id("theloginform"),10);
		return loginblock.isDisplayed();
	}
	
}
