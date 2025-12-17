package training.test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import training.base.BaseTest;
import training.pages.HomePage;
import training.pages.LoginPage;
import training.pages.VerifyIdentityPage;
import training.utilities.ScreenShot;

public class DevConsoleAndLogoutTest extends BaseTest{

	LoginPage loginpage;
	VerifyIdentityPage verifyidentitypage;
	HomePage homepage;
	ScreenShot screenshot;
	
	String methodname;

	@BeforeClass
	public void loginSetup() {
		
		WebDriver driver = launchApplication();
		loginpage = new LoginPage(driver);
		verifyidentitypage = new VerifyIdentityPage(driver);
		homepage = new HomePage(driver);
		screenshot = new ScreenShot(driver);
				
		String username = propertiesfile.getProperty("username");
		String password = propertiesfile.getProperty("password");
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		loginpage.clickLoginButton();
		verifyidentitypage.enterVerificationCode();
		verifyidentitypage.clickVerify();
	}
	
	@AfterClass
	public void ExitBrowser() {
		loginpage.close();
	}
	
	@AfterMethod
	public void aftermethod() {
		screenshot.getScreenShot(methodname);
	}
	
	@BeforeMethod
	public void UserMenu() {
		methodname="UserMenu";
		homepage.clickUserMenuLink();
	}
	
	@Test(priority=1)
	public void TC08_selectDeveloperConsoleMenu() {
		methodname="selectDeveloperConsoleMenu";
		homepage.clickDeveloperConsoleLink();
		String expectedoutput = "Developer Console";
		String actualoutput = homepage.validateDeveloperConsole();
		Assert.assertEquals(actualoutput,expectedoutput);
		homepage.closeDeveloperConsole();
		
	}
	
	@Test(priority=2)
	public void TC09_selectLogoutMenu() {
		methodname="selectLogoutMenu";
		homepage.clickLogoutLink();
		
		boolean result = loginpage.validateLoginPage();
		Assert.assertEquals(result, true);
		
	}
	
}
