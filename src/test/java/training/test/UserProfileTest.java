package training.test;

import org.apache.commons.io.FilenameUtils;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import training.base.BaseTest;
import training.pages.HomePage;
import training.pages.LoginPage;
import training.pages.UserProfilePage;
import training.pages.VerifyIdentityPage;
import training.utilities.ScreenShot;

public class UserProfileTest extends BaseTest{

	LoginPage loginpage;
	VerifyIdentityPage verifyidentitypage;
	HomePage homepage;
	UserProfilePage userprofilepage;
	ScreenShot screenshot;
	
	String methodname;
	
	@BeforeClass
	public void loginSetup() {
		
		WebDriver driver = launchApplication();
		loginpage = new LoginPage(driver);
		verifyidentitypage = new VerifyIdentityPage(driver);
		homepage = new HomePage(driver);
		userprofilepage = new UserProfilePage(driver);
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
	public void TC05_UserMenu() {
		methodname="UserMenu";
		
		homepage.clickUserMenuLink();
		
		Assert.assertEquals(homepage.validateUserMenu(), true);
		String[] expectedoutput = { "My Profile", "My Settings", "Developer Console", 
				"Switch to Lightning Experience", "Logout" };
		String[] actualoutput = homepage.validateUserMenuItems();
		Assert.assertEquals(actualoutput, expectedoutput);
	}
	
	@Test(dependsOnMethods="TC05_UserMenu")
	public void TC06A_selectMyProfileMenu() {
		methodname="selectMyProfileMenu";
		
		homepage.clickMyProfileLink();
		
		boolean result = userprofilepage.validateProfilePageIsDisplayed();
		Assert.assertEquals(result, true);
	}
	
	@Test(dependsOnMethods="TC06A_selectMyProfileMenu", priority=1)
	public void TC06B_editUserProfile() {
		methodname="editUserProfile";
		
		userprofilepage.clickEditProfileIcon();
		userprofilepage.clickAboutTab();
		String lastname = propertiesfile.getProperty("lastname");
		userprofilepage.enterLastName(lastname);
		userprofilepage.clickSaveAll();	
		
		boolean result = userprofilepage.validateProfileName().contains(lastname);
		Assert.assertEquals(result, true);
	}
	
	@Test(dependsOnMethods="TC06A_selectMyProfileMenu",priority=2)
	public void TC06C_postContent() {
		methodname="postContent";
		
		userprofilepage.clickPostLink();
		String postfeed = propertiesfile.getProperty("postfeed");
		userprofilepage.EnterContentToPost(postfeed);
		userprofilepage.clickShareButton();
		
		boolean result = userprofilepage.validatePostFeed(postfeed);
		Assert.assertEquals(result, true);
	}
	
	@Test(dependsOnMethods="TC06A_selectMyProfileMenu",priority=3)
	public void TC06D_uploadFile() {
		methodname="uploadFile";
		
		userprofilepage.clickFileLink();
		userprofilepage.clickUploadFilebutton();
		String uploadfilepath = propertiesfile.getProperty("uploadfilepath");
		userprofilepage.enterUploadFilePath(uploadfilepath);
		userprofilepage.clickShareButton();
		
		String filename = FilenameUtils.getBaseName(uploadfilepath);
		boolean result = userprofilepage.validateUploadFile(filename);
		Assert.assertEquals(result, true);
	}
	
	@Test(dependsOnMethods="TC06A_selectMyProfileMenu",priority=4)
	public void TC06E_addProfilePhoto() {
		methodname="addProfilePhoto";
		
		userprofilepage.hoverProfilePhoto();
		userprofilepage.clickAddPhotoLink();
		String profilephotopath = propertiesfile.getProperty("profilephotopath");
		userprofilepage.enterProfilePhotoPath(profilephotopath);
		userprofilepage.saveProfilePhoto();
		int xoffset = Integer.parseInt(propertiesfile.getProperty("imageXoffset"));
		int yoffset = Integer.parseInt(propertiesfile.getProperty("imageYoffset"));
		userprofilepage.cropThumbnailImage(xoffset, yoffset);
		userprofilepage.saveThumbnailImage();
		
		String expectedoutput = "Update";
		boolean result = userprofilepage.validateProfilePhotoUpdated(expectedoutput);
		Assert.assertEquals(result, true);
	}
}
