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
import training.pages.LeadsDetailsPage;
import training.pages.LeadsEditPage;
import training.pages.LeadsHomePage;
import training.pages.LeadsViewPage;
import training.pages.VerifyIdentityPage;
import training.utilities.ScreenShot;

public class LeadsTest extends BaseTest{

	LoginPage loginpage;
	VerifyIdentityPage verifyidentitypage;
	HomePage homepage;
	LeadsHomePage leadshomepage;
	LeadsViewPage leadsviewpage;
	LeadsEditPage leadseditpage;
	LeadsDetailsPage leadsdetailspage;
	ScreenShot screenshot;
	
	String methodname;
	
	@BeforeClass
	public void loginSetup() {
		
		WebDriver driver = launchApplication();
		loginpage = new LoginPage(driver);
		verifyidentitypage = new VerifyIdentityPage(driver);
		homepage = new HomePage(driver);
		leadshomepage = new LeadsHomePage(driver);
		leadsviewpage = new LeadsViewPage(driver);
		leadseditpage = new LeadsEditPage(driver);
		leadsdetailspage = new LeadsDetailsPage(driver);
		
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
	public void LeadsLink() {
		methodname="LeadsLink";
		
		homepage.clickLeadsLink();
	}
	
	@Test
	public void TC20_ValidateLeadsTabLink() {
		methodname="TC20_ValidateLeadsTabLink";
		
		String expectedoutput = "Leads";
		Assert.assertEquals(leadshomepage.validateLeadsPage(), expectedoutput);
	}
	
	@Test
	public void TC21_ValidateLeadsMenu() {
		methodname="TC21_ValidateLeadsMenu";
		
		leadshomepage.clickLeadsDropdown();
		Assert.assertEquals(leadshomepage.validateLeadsDropDown(), true);
		
		String[] expectedoutput = { "All Open Leads", "My Unread Leads", "Recently Viewed Leads", 
									"Today's Leads", "View - Custom 1", "View - Custom 2",};
		boolean result = leadshomepage.validateLeadsDropDownMenu(expectedoutput);
		Assert.assertEquals(result, true);
	}
	
	@Test()
	public void TC22_DefaultView() {
		methodname="TC22_DefaultView";
		
		leadshomepage.clickLeadsDropdown();
		String leadsview = propertiesfile.getProperty("leadsview");
		leadshomepage.selectLeadsView(leadsview);
		homepage.clickUserMenuLink();
		homepage.clickLogoutLink();
		
		String username = propertiesfile.getProperty("username");
		String password = propertiesfile.getProperty("password");
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		loginpage.clickLoginButton();
		
		homepage.clickLeadsLink();
		String actualoutput = leadshomepage.validateDefaultView();
		Assert.assertEquals(actualoutput,leadsview);
	
		
	}
	
	@Test()
	public void TC23_DefaultViewGo() {
		methodname="TC23_DefaultViewGo";
		
		leadshomepage.clickLeadsDropdown();
		String leadsview = propertiesfile.getProperty("leadsview");
		leadshomepage.selectLeadsView(leadsview);
		leadshomepage.clickGoButton();
		String actualselectedview = leadsviewpage.validateView();
		Assert.assertEquals(actualselectedview, leadsview);
	}
	
	@Test()
	public void TC24_CreateNewLead() {
		methodname="TC24_CreateNewLead";
		
		leadshomepage.clickNewButton();
		String leadlastname = propertiesfile.getProperty("leadlastname");
		leadseditpage.enterLastName(leadlastname);
		String companyname = propertiesfile.getProperty("companyname");
		leadseditpage.enterCompanyName(companyname);
		leadseditpage.clickSave();
		
		String actualnewlead = leadsdetailspage.validateNewLeadPage();
		Assert.assertEquals(actualnewlead, leadlastname);
		
		String actualleadname= leadsdetailspage.validateLeadsName();
		Assert.assertEquals(actualleadname, leadlastname);
		
		String actualcompany = leadsdetailspage.validateCompanyName();
		Assert.assertEquals(actualcompany, leadlastname);
		
	}
	
}
