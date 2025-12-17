package training.test;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import training.base.BaseTest;
import training.pages.HomePage;
import training.pages.LoginPage;
import training.pages.ResetPasswordPage;
import training.pages.VerifyIdentityPage;
import training.utilities.ScreenShot;

public class LoginTest extends BaseTest {

	LoginPage loginpage;
	VerifyIdentityPage verifyidentitypage;
	HomePage homepage;
	ResetPasswordPage resetpasswordpage;
	ScreenShot screenshot;
	String methodname;
	
	@BeforeMethod
	public void loginSetup() {
		WebDriver driver = launchApplication();
		loginpage = new LoginPage(driver);
		verifyidentitypage = new VerifyIdentityPage(driver);
		homepage = new HomePage(driver);
		resetpasswordpage = new ResetPasswordPage(driver);
		screenshot = new ScreenShot(driver);
	}
	
	@AfterMethod
	public void ExitBrowser() {
		screenshot.getScreenShot(methodname);
		loginpage.close();
	}
	
	@Test
		public void TC01_LoginErrorMessage() {
		methodname = "loginWithoutPassword";
		String expectedoutput = "Login | Salesforce";
		String actualoutput = loginpage.getPageTitle();
		Assert.assertEquals(actualoutput, expectedoutput);
		
		String username = propertiesfile.getProperty("username");
		loginpage.enterUsername(username);
		loginpage.clickLoginButton();
		
		expectedoutput = "Error: Please enter your password.";
		actualoutput = loginpage.validateLoginError();
		Assert.assertEquals(actualoutput, expectedoutput);
	}
	
	@Test
	public void TC02_LoginToSalesForce() {
		methodname = "loginWithUsernamePassword";
		String username = propertiesfile.getProperty("username");
		String password = propertiesfile.getProperty("password");
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		loginpage.clickLoginButton();
		verifyidentitypage.enterVerificationCode();
		verifyidentitypage.clickVerify();
		
		String expectedoutput = "Home";
		String actualupdate = homepage.validateHomePage();
		Assert.assertEquals(actualupdate, expectedoutput);
	}
	
	@Test
	public void TC03_CheckRememberMe() {
		methodname = "loginWithRememeberMe";
		String username = propertiesfile.getProperty("username");
		String password = propertiesfile.getProperty("password");
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		loginpage.checkRememberMeChkbox();
		loginpage.clickLoginButton();
		verifyidentitypage.enterVerificationCode();
		verifyidentitypage.clickVerify();
		homepage.clickUserMenuLink();
		homepage.clickLogoutLink();
		
		String actualoutput = loginpage.validateUserName();
		Assert.assertEquals(actualoutput, username);
		boolean actualupdate = loginpage.validateRememberMeIsChecked();
		Assert.assertEquals(actualupdate, true);
	}
	
	@Test
	public void TC04A_ForgotPassword() {
		methodname = "forgotpassword";
		String username = propertiesfile.getProperty("username");
		loginpage.clickForgotPasswordLink();
		
		String expectedoutput = "Reset Your Password | Salesforce";
		String actualoutput = resetpasswordpage.getPageTitle();
		Assert.assertEquals(actualoutput, expectedoutput);
		resetpasswordpage.enterUsername(username);
		resetpasswordpage.clickContinue();
		expectedoutput = "Check Your Email";
		actualoutput = resetpasswordpage.validateEmailSent();
		Assert.assertEquals(actualoutput, expectedoutput);
	}
	
	@Test
	public void TC04B_loginWithInvalidUsernamePassword() {
		methodname = "loginWithInvalidUsernamePassword";
		String invalidusername = propertiesfile.getProperty("invalidusername");
		String invalidpassword = propertiesfile.getProperty("invalidpassword");
		loginpage.enterUsername(invalidusername);
		loginpage.enterPassword(invalidpassword);
		loginpage.clickLoginButton();
		
		String expectedoutput = "Error: Please check your username and password. If you still can't log in, contact your Salesforce administrator.";
		String actualoutput = loginpage.validateLoginError();
		Assert.assertEquals(actualoutput, expectedoutput);
	}
	
	
}
