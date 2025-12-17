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
import training.pages.OptyDetailsPage;
import training.pages.OptyEditPage;
import training.pages.OptyHomePage;
import training.pages.OptyPipelineReportPage;
import training.pages.OptyQuarterlySummaryPage;
import training.pages.OptyStuckReportPage;
import training.pages.VerifyIdentityPage;
import training.utilities.ScreenShot;

public class OpportunityTest extends BaseTest{

	LoginPage loginpage;
	VerifyIdentityPage verifyidentitypage;
	HomePage homepage;
	OptyHomePage optyhomepage;
	OptyEditPage optyeditpage;
	OptyDetailsPage optydetailspage;
	OptyPipelineReportPage optypipelinereportpage;
	OptyStuckReportPage optystuckreportpage;
	OptyQuarterlySummaryPage optyquarterlysummarypage;
	ScreenShot screenshot;
	
	String methodname;
	
	@BeforeClass
	public void loginSetup() {
		
		WebDriver driver = launchApplication();
		loginpage = new LoginPage(driver);
		verifyidentitypage = new VerifyIdentityPage(driver);
		homepage = new HomePage(driver);
		optyhomepage = new OptyHomePage(driver);
		optyeditpage = new OptyEditPage(driver);
		optydetailspage = new OptyDetailsPage(driver);
		optypipelinereportpage = new OptyPipelineReportPage(driver);
		optystuckreportpage = new OptyStuckReportPage(driver);
		optyquarterlysummarypage = new OptyQuarterlySummaryPage(driver);
		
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
	public void TC15_Oppurtunity() {
		methodname="TC15_Oppurtunity";
		
		homepage.clickOppurtunityLink();
	}
	
	@Test
	public void TC15_ValidateOppurtunity() {
		methodname="TC15_ValidateOppurtunity";
		
		Assert.assertEquals(optyhomepage.validateOptyDropDown(), true);
		String[] expectedoutput = { "All Opportunities", "Closing Next Month","Closing This Month", 
				"My Opportunities","New Last Week","New This Week","Opportunity Pipeline","Private",
				"Recently Viewed Opportunities","Won" };
		String[] actualoutput = optyhomepage.validateOptyDropDownMenu();
		Assert.assertEquals(actualoutput, expectedoutput);
	}
	
	@Test()
	public void TC16_createNewOpportunity() {
		methodname="TC16_createNewOpportunity";
		
		optyhomepage.clickNewOptyButton();
		
		String expectedoutput = "New Opportunity";
		String actualoutput = optyeditpage.validateOptyEditPage();
		Assert.assertEquals(actualoutput, expectedoutput);
		
		String optyname = propertiesfile.getProperty("optyname");
		optyeditpage.enterOptyName(optyname);
		String optyaccname = propertiesfile.getProperty("optyaccname");
		optyeditpage.enterOptyAccName(optyaccname);
		String leadsrc = propertiesfile.getProperty("leadsrc");
		optyeditpage.selectLeadSource(leadsrc);
		optyeditpage.clickCloseDate();
		optyeditpage.clickToday();
		String stage = propertiesfile.getProperty("stage");
		optyeditpage.selectOptyStage(stage);
		String probability = propertiesfile.getProperty("probability");
		optyeditpage.enterProbability(probability);
		String campaignsrc = propertiesfile.getProperty("campaignsrc");
		optyeditpage.enterCampaignSource(campaignsrc);
		optyeditpage.clickSave();
		
		actualoutput = optydetailspage.validateOptyName();
		Assert.assertEquals(actualoutput, optyname);
		
		actualoutput = optydetailspage.validateOptyAccName();
		Assert.assertEquals(actualoutput, optyaccname);
	}
	
	@Test()
	public void TC17_createOptyPipilineReport() {
		methodname="TC17_createOptyPipilineReport";
		
		optyhomepage.clickOptypipilineLink();
		optypipelinereportpage.validateOptyPipelineReportPage();
		
	}
	
	@Test()
	public void TC18_createStuckOptyReport() {
		methodname="TC18_createStuckOptyReport";
		optyhomepage.clickStuckOptyLink();
		optystuckreportpage.validatestuckoptyReportPage();
	}
	
	@Test()
	public void TC19_createQuarterlySummaryReport() {
		methodname="TC19_createQuarterlySummaryReport";
		
		String interval = propertiesfile.getProperty("interval");
		optyhomepage.selectInterval(interval);
		
		String include = propertiesfile.getProperty("include");
		optyhomepage.selectInclude(include);
		
		optyhomepage.clickRunReport();
		
		String actualoutput = optyquarterlysummarypage.validateIntervalCriteria();
		Assert.assertEquals(actualoutput,interval);
		
		actualoutput = optyquarterlysummarypage.validateIncludeCriteria();
		Assert.assertEquals(actualoutput,include);
	}
}
