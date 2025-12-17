package training.test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import training.base.BaseTest;
import training.pages.CustomizeMyTabsPage;
import training.pages.HomePage;
import training.pages.LoginPage;
import training.pages.UserSettingsPage;
import training.pages.VerifyIdentityPage;
import training.utilities.ScreenShot;

public class UserSettingsTest extends BaseTest{

	LoginPage loginpage;
	VerifyIdentityPage verifyidentitypage;
	HomePage homepage;
	UserSettingsPage usersettingspage;
	CustomizeMyTabsPage customizemytabspage;
	ScreenShot screenshot;
	
	String methodname;
	
	@BeforeClass
	public void loginSetup() {
		
		WebDriver driver = launchApplication();
		loginpage = new LoginPage(driver);
		verifyidentitypage = new VerifyIdentityPage(driver);
		homepage = new HomePage(driver);
		usersettingspage = new UserSettingsPage(driver);
		screenshot = new ScreenShot(driver);
		customizemytabspage = new CustomizeMyTabsPage(driver);
		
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
	
	@Test
	public void UserMenu() {
		methodname="UserMenu";
		homepage.clickUserMenuLink();
	}
	
	@Test(dependsOnMethods="UserMenu")
	public void TC07A_selectMySettingsMenu() {
		methodname="selectMySettingsMenu";
		homepage.clickMySettingsLink();
		
		String expectedoutput = "My Settings";
		String actualoutput = usersettingspage.validateMySettingsPage();
		Assert.assertEquals(actualoutput, expectedoutput);
	}
	
	@Test(dependsOnMethods="TC07A_selectMySettingsMenu", priority=1)
	public void TC07B_EditPersonalSetting() {
		methodname="EditPersonalSetting";
		usersettingspage.clickPersonalSetting();
		usersettingspage.clickLoginHistoryLink();
		usersettingspage.clickDownloadHistoryLink();
		
		String expectedoutput = "Login History";
		String actualoutput = usersettingspage.validateLoginHistoryPage();
		Assert.assertEquals(actualoutput, expectedoutput);
	}
	
	@Test(dependsOnMethods="TC07A_selectMySettingsMenu",priority=2)
	public void TC07C_EditDisplayAndLayoutSetting() {
		methodname="EditDisplayAndLayoutSetting";
		usersettingspage.clickDisplayAndLayoutSetting();
		usersettingspage.clickCustomizeMyTabsLink();
		String customapp = propertiesfile.getProperty("customapp");
		customizemytabspage.selectCustomAppDropDown(customapp);
		String customapptab = propertiesfile.getProperty("customapptab");
		customizemytabspage.selectFromAvailabletabs(customapptab);
		customizemytabspage.clickAddButton();
		
		boolean result = customizemytabspage.validateNewTabAdded(customapptab);
		Assert.assertEquals(result, true);
		
		customizemytabspage.clickSaveButton();
		
		result = homepage.validateNewTabAdded(customapp, customapptab);
		Assert.assertEquals(result, true);
		
		result = homepage.validateNewTabAdded("sales", customapptab);
		Assert.assertEquals(result, true);
		
		result = homepage.validateNewTabAdded("Marketing CRM Classic", customapptab);
		Assert.assertEquals(result, true);
	}
	
}
