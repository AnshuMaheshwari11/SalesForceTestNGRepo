package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class UserProfilePage extends BasePage {

	public UserProfilePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id="chatterTab")
	WebElement pageinfo;
	
	@FindBy(xpath="//a[@class='contactInfoLaunch editLink']")
	WebElement editProfile;
	
	@FindBy(id="contactInfoContentId")
	WebElement aboutcontactframe;
	
	@FindBy(xpath="//li[@id='aboutTab']/a")
	WebElement abouttab;
	
	@FindBy(id="lastName")
	WebElement lastname;
	
	@FindBy(xpath="//input[@value='Save All']")
	WebElement saveallbutton;
	
	@FindBy(id="publisherAttachTextPost")
	WebElement postlink;
	
	@FindBy(xpath="//iframe[@class='cke_wysiwyg_frame cke_reset']")
	WebElement postframe;
	
	@FindBy(xpath="//body[contains(text(),'Share an update')]")
	WebElement posttextbox;
	
	@FindBy(id="publishersharebutton")
	WebElement sharebutton;
	
	@FindBy(id="publisherAttachContentPost")
	WebElement filelink;
	
	@FindBy(id="chatterUploadFileAction")
	WebElement uploadfilebutton;
	
	@FindBy(id="chatterFile")
	WebElement choosefilebutton;
	
	@FindBy(className="chatter-photo")
	WebElement profilephoto;
	
	@FindBy(id="uploadLink") //xpath="//a[text()='Add Photo']"
	WebElement addphotolink;
	
	@FindBy(id="uploadPhotoContentId") 
	WebElement photocontentframe;
	
	@FindBy(className="fileInput")
	WebElement uploadphotoinput;
	
	@FindBy(id="j_id0:uploadFileForm:uploadBtn") 
	WebElement savebutton;
	
	@FindBy(className="imgCrop_selArea")
	WebElement photocroparea;
	
	@FindBy(id="j_id0:j_id7:save") 
	WebElement saveimagebutton;
	
	@FindBy(id="tailBreadcrumbNode") 
	WebElement profilename;
	
	@FindBy(xpath="//span[@class='feeditemtext cxfeeditemtext']/p") 
	WebElement postedfeed;
	
	@FindBy(xpath="//div[@class='contentFileTitle']/a/span") 
	WebElement uploadedfile;
	
	//Edit Profile
	public void clickEditProfileIcon(){
		waitForElement(editProfile,10);
		editProfile.click();
	}
	
	public void clickAboutTab() {
		switchToFrameElement(aboutcontactframe);
		waitForElement(abouttab,10);
		abouttab.click();
		switchToDefaultContent();
	}
	
	public void enterLastName(String lname) {
		switchToFrameElement(aboutcontactframe);
		lastname.clear();
		lastname.sendKeys(lname);
		switchToDefaultContent();
	}
	
	public void clickSaveAll() {
		switchToFrameElement(aboutcontactframe);
		saveallbutton.click();
		switchToDefaultContent();
	}
	
	//Post Content
	public void clickPostLink(){
		waitForElement(postlink, 10);
		postlink.click();
	}
	
	public void EnterContentToPost(String content) {
		switchToFrameElement(postframe);
		posttextbox.sendKeys(content);
		switchToDefaultContent();
	}
	
	public void clickShareButton() {
		sharebutton.click();
	}
	
	// Upload File
	public void clickFileLink(){
		waitForElement(filelink, 10);
		filelink.click();
	}
	
	public void clickUploadFilebutton(){
		waitForElement(uploadfilebutton, 10);
		uploadfilebutton.click();
	}
	
	public void enterUploadFilePath(String filepath){
		choosefilebutton.sendKeys(filepath);
	}
	
	//Add Profile Photo
	public void hoverProfilePhoto(){
		hoverToElement(profilephoto);
	}
	
	public void clickAddPhotoLink(){
		addphotolink.click();
	}
	
	public void enterProfilePhotoPath(String profilephotopath) {
		switchToFrameElement(photocontentframe);
		uploadphotoinput.sendKeys(profilephotopath);
		switchToDefaultContent();
	}
	
	public void saveProfilePhoto() {
		switchToFrameElement(photocontentframe);
		savebutton.click();
		switchToDefaultContent();
	}
	
	public void cropThumbnailImage(int xoffset, int yoffset) {
		switchToFrameElement(photocontentframe);
		waitForElement(photocroparea, 10);
		moveElement(photocroparea,xoffset,yoffset);
		switchToDefaultContent();
	}
	
	public void saveThumbnailImage() {
		switchToFrameElement(photocontentframe);
		saveimagebutton.click();
		switchToDefaultContent();
	}
	
	public boolean validateProfilePageIsDisplayed() {
		return pageinfo.getAttribute("class").contains("userProfilePage");
	}
	
	public String validateProfileName() {
		return profilename.getText();
	}
	
	public boolean validatePostFeed(String texttobepresent) {
		waitForElementWithText(postedfeed,10,texttobepresent);
		return postedfeed.getText().equals(texttobepresent);
	}

	public boolean validateUploadFile(String filename) {
		waitForElementWithText(uploadedfile,10,filename);
		return uploadedfile.getText().equals(filename);
	}
	
	public boolean validateProfilePhotoUpdated(String linktext) {
		waitForElementWithText(addphotolink, 10, linktext);
		return addphotolink.getText().equals(linktext);
	}
}
