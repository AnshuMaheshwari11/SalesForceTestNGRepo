package training.test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import training.base.BaseTest;
import training.pages.CalenderNewEventPage;
import training.pages.CalenderViewPage;
import training.pages.CustomizeMyTabsPage;
import training.pages.HomePage;
import training.pages.LoginPage;
import training.pages.ShowAllTabsPage;
import training.pages.UserProfilePage;
import training.pages.VerifyIdentityPage;
import training.utilities.ScreenShot;

public class RandomScenarioTest extends BaseTest{

	LoginPage loginpage;
	VerifyIdentityPage verifyidentitypage;
	HomePage homepage;
	UserProfilePage userprofilepage;
	ShowAllTabsPage showalltabspage;
	CustomizeMyTabsPage customizemytabspage;
	CalenderViewPage calenderviewpage;
	CalenderNewEventPage calenderneweventpage;
	ScreenShot screenshot;
	
	String methodname;
	
	@BeforeClass
	public void loginSetup() {
		
		WebDriver driver = launchApplication();
		loginpage = new LoginPage(driver);
		verifyidentitypage = new VerifyIdentityPage(driver);
		homepage = new HomePage(driver);
		userprofilepage = new UserProfilePage(driver);
		showalltabspage = new ShowAllTabsPage(driver);
		customizemytabspage = new CustomizeMyTabsPage(driver);
		calenderviewpage = new CalenderViewPage(driver);
		calenderneweventpage = new CalenderNewEventPage(driver);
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
	
	@Test
	public void TC33_VerifyloggedInUser() {
		methodname="TC33_VerifyloggedInUser";
		
		homepage.clickHomeLink();
		
		homepage.clickCurrentUserNameLink();
		
		boolean result = userprofilepage.validateProfilePageIsDisplayed();
		Assert.assertEquals(result, true);
	}
	
	@Test
	public void TC34_EditLastName() {
		methodname="TC34_EditLastName";
		
		homepage.clickHomeLink();
		homepage.clickCurrentUserNameLink();
		
		userprofilepage.clickEditProfileIcon();
		userprofilepage.clickAboutTab();
		userprofilepage.enterLastName("ABCD");
		userprofilepage.clickSaveAll();	
		
		boolean result = userprofilepage.validateProfileName().contains("ABCD");
		Assert.assertEquals(result, true);
		
		result = homepage.validateUserMenuLabel().contains("ABCD");
		Assert.assertEquals(result, true);
		
		
	}
	
	@Test
	public void TC35_CustomizeTabRemoval() {
		methodname="TC35_CustomizeTabRemoval";
		
		homepage.clickplusicon();
		
		String actualoutput = showalltabspage.validateAllTabsPage();
		Assert.assertEquals(actualoutput, "All Tabs");
		
		showalltabspage.clickCustomizeMyTabsButton();
		String customapp = "Content";
		customizemytabspage.selectCustomAppDropDown(customapp);
		
		String tabtoremove = "Libraries";
		customizemytabspage.selectTabToRemove(tabtoremove);
		customizemytabspage.clickRemoveButton();
		boolean result = customizemytabspage.validateTabRemovedFromSelectedTabs(tabtoremove);
		Assert.assertEquals(result, true);
		
		customizemytabspage.clickSaveButton();
		actualoutput = showalltabspage.validateAllTabsPage();
		Assert.assertEquals(actualoutput, "All Tabs");
		
		homepage.clickUserMenuLink();
		homepage.clickLogoutLink();
		
		String username = propertiesfile.getProperty("username");
		String password = propertiesfile.getProperty("password");
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		loginpage.clickLoginButton();
		
		result = homepage.validateTabRemoval(tabtoremove);
		Assert.assertEquals(result, true);
	}
	
	@Test
	public void TC36_BlockCalEvent() {
		methodname="TC36_BlockCalEvent";
		
		homepage.clickCurrentDateLink();
		boolean result = calenderviewpage.validateCalenderViewPage().contains("Calendar");
		Assert.assertEquals(result, true);
		
		String starttime = "8:00 PM";
		calenderviewpage.clickStartHourforEvent(starttime);
		
		result = calenderneweventpage.validateCalNewEventPage().contains("New Event");
		Assert.assertEquals(result, true);
		
		String subject = "Other";
		calenderneweventpage.clickSubjectSearchIcon();
		calenderneweventpage.selectSubject(subject);
		
		String endtime = "9:00 PM";
		calenderneweventpage.clickEndTime();
		calenderneweventpage.selectEndTimefromTimePicker(endtime);
		
		calenderneweventpage.clickSaveButton();
		
		Assert.assertEquals(calenderviewpage.validateEventBlock(starttime), subject);

	}
}
