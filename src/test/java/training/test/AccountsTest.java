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
import training.pages.AccountsCreateOrEditViewPage;
import training.pages.AccountsDetailsPage;
import training.pages.AccountsEditPage;
import training.pages.AccountsHomePage;
import training.pages.AccountsMergeAccountsPage;
import training.pages.AccountsSavedReportPage;
import training.pages.AccountsUnSavedReportPage;
import training.pages.AccountsViewPage;
import training.pages.VerifyIdentityPage;
import training.utilities.ScreenShot;

public class AccountsTest extends BaseTest{

	LoginPage loginpage;
	VerifyIdentityPage verifyidentitypage;
	HomePage homepage;
	AccountsHomePage accountshomepage;
	AccountsEditPage accountseditpage;
	AccountsDetailsPage accountsdetailspage;
	AccountsCreateOrEditViewPage accountscreateoreditviewpage;
	AccountsViewPage accountsviewpage;
	AccountsMergeAccountsPage accountsmergeaccountspage;
	AccountsUnSavedReportPage accountsunsavedreportpage;
	AccountsSavedReportPage accountssavedreportpage;
	ScreenShot screenshot;
	
	String methodname;
	
	@BeforeClass
	public void loginSetup() {
		
		WebDriver driver = launchApplication();
		loginpage = new LoginPage(driver);
		verifyidentitypage = new VerifyIdentityPage(driver);
		homepage = new HomePage(driver);
		accountshomepage = new AccountsHomePage(driver);
		accountseditpage = new AccountsEditPage(driver);
		accountsdetailspage = new AccountsDetailsPage(driver);
		accountscreateoreditviewpage = new AccountsCreateOrEditViewPage(driver);
		accountsviewpage = new AccountsViewPage(driver);
		accountsmergeaccountspage = new AccountsMergeAccountsPage(driver);
		accountsunsavedreportpage = new AccountsUnSavedReportPage(driver);
		accountssavedreportpage = new AccountsSavedReportPage(driver);	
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
	public void Accounts() {
		methodname="Accounts";
		
		homepage.clickAccountsLink();
	}
	
	@Test
	public void TC10_CreateNewAccount() {
		methodname="TC10_CreateNewAccount";
		
		String expectedoutput = "Accounts";
		Assert.assertEquals(accountshomepage.validateAccountsPage(), expectedoutput);
		
		accountshomepage.clickNewButton();
		
		String newaccountname = propertiesfile.getProperty("newaccountname");
		accountseditpage.enterAccountName(newaccountname);
		String accounttype = propertiesfile.getProperty("accounttype");
		accountseditpage.selectAccountType(accounttype);
		String custpriority = propertiesfile.getProperty("custpriority");
		accountseditpage.selectCustomerPriority(custpriority);
		accountseditpage.clickSave();
		
		String actualoutput = accountsdetailspage.validateNewAccountPage();
		Assert.assertEquals(actualoutput, newaccountname);
		
		boolean result = accountsdetailspage.validateAccountName(newaccountname);
		Assert.assertEquals(result, true);
		actualoutput = accountsdetailspage.validateAccountType();
		Assert.assertEquals(actualoutput, accounttype);
		actualoutput = accountsdetailspage.validateCustomerPriority();
		Assert.assertEquals(actualoutput, custpriority);
	}
	
	@Test
	public void TC11_CreateNewView() {
		methodname="TC11_CreateNewView";
		
		accountshomepage.clickCreateNewViewLink();
		
		String accountsviewname = propertiesfile.getProperty("accountsviewname");
		accountscreateoreditviewpage.enterViewName(accountsviewname);
		String accountsviewuniqname = propertiesfile.getProperty("accountsviewuniqname");
		accountscreateoreditviewpage.enterViewUniqName(accountsviewuniqname);
		accountscreateoreditviewpage.clickSaveButton();
		
		String actualoutput = accountsviewpage.validateView();
		Assert.assertEquals(actualoutput, accountsviewname);
	}
	
	@Test
	public void TC12_AccountsEditView() {
		methodname="TC12_AccountsEditView";
		
		accountshomepage.clickEditLink();
		
		String expectedoutput = "Edit View";
		Assert.assertEquals(accountscreateoreditviewpage.validateDisplayedPage(), expectedoutput);
		
		String accountsupdatedviewname = propertiesfile.getProperty("accountsupdatedviewname");
		accountscreateoreditviewpage.enterViewName(accountsupdatedviewname);
		
		String filterfield = propertiesfile.getProperty("filterfield");
		accountscreateoreditviewpage.selectFilterField(filterfield);
		
		String filteroperator = propertiesfile.getProperty("filteroperator");
		accountscreateoreditviewpage.selectFilterOperator(filteroperator);
		
		String filltervalue = propertiesfile.getProperty("filtervalue");
		accountscreateoreditviewpage.enterFilterValue(filltervalue);
		
		String fieldtoadd = propertiesfile.getProperty("fieldtoadd");
		accountscreateoreditviewpage.selectAvailableField(fieldtoadd);
		
		accountscreateoreditviewpage.clickAddButton();
		
		accountscreateoreditviewpage.clickSaveButton();
		
		String actualoutput = accountsviewpage.validateView();
		Assert.assertEquals(actualoutput, accountsupdatedviewname);
		
		boolean result = accountsviewpage.validateViewColumn(fieldtoadd);
		Assert.assertEquals(result, true);
		
		result = accountsviewpage.validateViewFilter(filltervalue);
		Assert.assertEquals(result, true);
		
	}
	
	@Test
	public void TC13_MergeAccounts() {
		methodname="TC13_MergeAccounts";
		
		accountshomepage.clickMergeAccountsLink();
		
		String expectedoutput = "Merge My Accounts";
		Assert.assertEquals(accountsmergeaccountspage.validateMergePage(), expectedoutput);
		
		String searchtexttomerge = propertiesfile.getProperty("searchtexttomerge");
		accountsmergeaccountspage.enterSearchText(searchtexttomerge);
		
		accountsmergeaccountspage.clickFindAccountsButton();
		
		expectedoutput = accountsmergeaccountspage.selectAccountsToMerge();
		accountsmergeaccountspage.clickNextButton();
		accountsmergeaccountspage.clickSaveButton();
		
		accountsmergeaccountspage.acceptPopupAlert();
		
		Assert.assertEquals(accountshomepage.validateMergeAccountName(), expectedoutput);
		
	}
	
	@Test
	public void TC14_createAccountsLastActivityReport() {
		methodname="TC14_createAccountsLastActivityReport";
		
		accountshomepage.clickAccountsLastActvityReportLink();
		
		String expectedoutput = "Unsaved Report";
		Assert.assertEquals(accountsunsavedreportpage.validateReportPage(), expectedoutput);
		
		accountsunsavedreportpage.clickDateField();
		accountsunsavedreportpage.clickCreatedDate();
		accountsunsavedreportpage.clickFromDateIcon();
		accountsunsavedreportpage.clickFromDateToday();
		accountsunsavedreportpage.clickToDateIcon();
		accountsunsavedreportpage.clickToDateToday();
		
		boolean result = accountsunsavedreportpage.validateReportAccountList();
		Assert.assertEquals(result,true);
		
		accountsunsavedreportpage.clickSaveButton();
		
		String reportname = propertiesfile.getProperty("reportname");
		accountsunsavedreportpage.enterReportName(reportname);
		accountsunsavedreportpage.enterReportUniqueName();
		
		accountsunsavedreportpage.clickSaveAndRunButton();
		
		Assert.assertEquals(accountssavedreportpage.validateSavedReportPage(), reportname);
		
	}
		
}
