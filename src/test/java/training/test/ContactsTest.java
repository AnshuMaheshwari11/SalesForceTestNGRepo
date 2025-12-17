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
import training.pages.ContactsCreateViewPage;
import training.pages.ContactsDetailsPage;
import training.pages.ContactsEditPage;
import training.pages.ContactsHomePage;
import training.pages.ContactsViewPage;
import training.pages.VerifyIdentityPage;
import training.utilities.ScreenShot;

public class ContactsTest extends BaseTest{

	LoginPage loginpage;
	VerifyIdentityPage verifyidentitypage;
	HomePage homepage;
	ContactsHomePage contactshomepage;
	ContactsEditPage contactseditpage;
	ContactsDetailsPage contactsdetailspage;
	ContactsCreateViewPage contactscreateviewpage;
	ContactsViewPage contactsviewpage;
	ScreenShot screenshot;
	
	String methodname;
	
	@BeforeClass
	public void loginSetup() {
		
		WebDriver driver = launchApplication();
		loginpage = new LoginPage(driver);
		verifyidentitypage = new VerifyIdentityPage(driver);
		homepage = new HomePage(driver);
		contactshomepage = new ContactsHomePage(driver);
		contactseditpage = new ContactsEditPage(driver);
		contactsdetailspage = new ContactsDetailsPage(driver);
		contactscreateviewpage = new ContactsCreateViewPage(driver);
		contactsviewpage = new ContactsViewPage(driver);
		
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
	public void Contacts() {
		methodname="Contacts";
		
		homepage.clickContactsLink();
	}
	
	@Test
	public void TC25_CreateNewContact() {
		methodname="TC25_CreateNewContact";
		
		String expectedoutput = "Contacts";
		Assert.assertEquals(contactshomepage.validateContactsPage(), expectedoutput);
		
		contactshomepage.clickNewButton();
		
		String contactname = propertiesfile.getProperty("contactname");
		contactseditpage.enterLastName(contactname);
		String contactaccname = propertiesfile.getProperty("contactaccname");
		contactseditpage.enterAccountName(contactaccname);
		contactseditpage.clickSave();
		
		String actualoutput = contactsdetailspage.validateNewContactPage();
		Assert.assertEquals(actualoutput, contactname);
		
		actualoutput = contactsdetailspage.validateContactName();
		Assert.assertEquals(actualoutput, contactname);
		
		actualoutput = contactsdetailspage.validateAccountName();
		Assert.assertEquals(actualoutput, contactaccname);
	}
	
	@Test
	public void TC26_CreateNewView() {
		methodname="TC26_CreateNewView";
		
		contactshomepage.clickCreateNewViewLink();
		
		String contactsviewname = propertiesfile.getProperty("contactsviewname");
		contactscreateviewpage.enterViewName(contactsviewname);
		String contactsviewuniqname = propertiesfile.getProperty("contactsviewuniqname");
		contactscreateviewpage.enterViewUniqName(contactsviewuniqname);
		contactscreateviewpage.clickSaveButton();
		
		String actualoutput = contactsviewpage.validateView();
		Assert.assertEquals(actualoutput, contactsviewname);
	}
	
	@Test()
	public void TC27_checkRecentlyCreatedContact() {
		methodname="TC27_checkRecentlyCreatedContact";
		
		String contactmode = propertiesfile.getProperty("contactmode");
		contactshomepage.selectMode(contactmode);
		
		boolean result = contactshomepage.validateRecentContacts();
		Assert.assertEquals(result,true);
	}
	
	@Test()
	public void TC28_checkMyContactsView() {
		methodname="TC28_checkMyContactsView";
		
		String contactsview = propertiesfile.getProperty("contactsview");
		contactshomepage.selectContactsView(contactsview);
		
		String actualselectedview = contactsviewpage.validateView();
		Assert.assertEquals(actualselectedview, contactsview);
	}
	
	@Test()
	public void TC29_ViewContact() {
		methodname="TC29_ViewContact";
		
		String contactname = propertiesfile.getProperty("contactname");
		contactshomepage.selectContact(contactname);
		
		String actualoutput = contactsdetailspage.validateNewContactPage();
		Assert.assertEquals(actualoutput, contactname);
		
		actualoutput = contactsdetailspage.validateContactName();
		Assert.assertEquals(actualoutput, contactname);
	}
	
	@Test
	public void TC30_CreateNewViewError() {
		methodname="TC30_CreateNewViewError";
		
		contactshomepage.clickCreateNewViewLink();
		
		contactscreateviewpage.enterViewUniqName("EFGH");
		contactscreateviewpage.clickSaveButton();
		
		String errormsg = "Error: You must enter a value";
		String actualoutput = contactscreateviewpage.validateErrorMsg();
		Assert.assertEquals(actualoutput, errormsg);
	}
	
	@Test
	public void TC31_CancelNewView() {
		methodname="TC31_CancelNewView";
		
		contactshomepage.clickCreateNewViewLink();
		
		contactscreateviewpage.enterViewName("ABCD");
		contactscreateviewpage.enterViewUniqName("EFGH");
		contactscreateviewpage.clickCancelButton();
		
		boolean result = contactshomepage.validateCreateViewCancelled("ABCD");
		Assert.assertEquals(result, true);
	}
	
	@Test
	public void TC32_CreateNewViewWithOtherAccName() {
		methodname="TC32_CreateNewViewWithOtherAccName";
		
		String expectedoutput = "Contacts";
		Assert.assertEquals(contactshomepage.validateContactsPage(), expectedoutput);
		
		contactshomepage.clickNewButton();
		
		String contactname = "Indian";
		contactseditpage.enterLastName(contactname);
		String contactaccname = "Global Media";
		contactseditpage.enterAccountName(contactaccname);
		contactseditpage.clickSave();
		
		String actualoutput = contactsdetailspage.validateNewContactPage();
		Assert.assertEquals(actualoutput, contactname);
		
		actualoutput = contactsdetailspage.validateContactName();
		Assert.assertEquals(actualoutput, contactname);
		
		actualoutput = contactsdetailspage.validateAccountName();
		Assert.assertEquals(actualoutput, contactaccname);
	}
	
}
