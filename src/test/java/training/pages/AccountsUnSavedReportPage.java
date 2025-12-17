package training.pages;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class AccountsUnSavedReportPage extends BasePage {

	public AccountsUnSavedReportPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(className="pageDescription")
	WebElement verifypage;
	
	@FindBy(id="ext-gen20")
	WebElement datefield;
	
	@FindBy(xpath="//div[text()='Created Date']")
	WebElement createddate;
	
	@FindBy(name="startDate")
	WebElement fromedate;
	
	@FindBy(xpath="//input[@name='startDate']/following-sibling::img")
	WebElement fromdateicon;
	
	@FindBy(xpath="//li[@id='x-menu-el-ext-comp-1044']//button[text()='Today']")
	WebElement fromdatetoday;
	
	@FindBy(name="endDate")
	WebElement todate;
	
	@FindBy(xpath="//input[@name='endDate']/following-sibling::img")
	WebElement todateicon;
	
	
	@FindBy(xpath="//li[@id='x-menu-el-ext-comp-1047']//button[text()='Today']")
	WebElement todatetoday;
	
	
	@FindBy(xpath="//div[contains(@class,'x-grid3-row rb-count-row')]//b")
	WebElement grandtotal;
	
	@FindBy(xpath="//div[contains(@class,'x-grid3-col-LAST_UPDATE')]")
	List<WebElement> modifieddatelist;
	
	@FindBy(xpath="//button[text()='Save']")
	WebElement savebutton;
	
	@FindBy(name="reportName")
	WebElement reportname;
	
	@FindBy(name="reportDevName")
	WebElement reportuniqname;
	
	@FindBy(xpath="//button[(text()='Save and Run Report')]")
	WebElement saveandrunbutton;
	
	@FindBy(id="ext-stateCountryPicklistWarningX")
	WebElement popupclose;
	
	public void clickDateField() {
		datefield.click();
	}

	public void clickCreatedDate() {
		waitForElement(createddate, 10);
		createddate.click();
	}
	
	public void clickFromDateIcon() {
		waitForElement(fromdateicon, 10);
		fromdateicon.click();
	}
	
	public void clickFromDateToday() {
		fromdatetoday.click();
		System.out.println("startdate:" + fromedate.getAttribute("value"));
	}
	
	public void clickToDateIcon() {
		waitForElement(todateicon, 10);
		todateicon.click();
	}
	
	public void clickToDateToday() {
		todatetoday.click();
		System.out.println("enddate:" + todate.getAttribute("value"));
	}
	
	public void clickSaveButton() {
		savebutton.click();
	}
	
	public void enterReportName(String name) {
		reportname.sendKeys(name);
	}
	
	public void enterReportUniqueName() {
		reportuniqname.click();
		reportuniqname.sendKeys("_uniq");
	}
	
	public void clickSaveAndRunButton() {
		waitForElementToClickable(saveandrunbutton,10);
		saveandrunbutton.click();
		String parent = driver.getWindowHandle();
		for(String window : driver.getWindowHandles()){
			if(!window.equals(parent))
				driver.switchTo().window(window);
		}
		clickPopUpCloseButton();
		driver.switchTo().window(parent);
	}
	
	public void clickPopUpCloseButton() {
		waitForElementToLocate(By.id("ext-stateCountryPicklistWarningX"),10);
		waitForElementToClickable(popupclose,10);
		popupclose.click();
	}
	
	public String validateReportPage() {
		return verifypage.getText();
	}
	
	public boolean validateReportAccountList() {
		
		System.out.println("grandtotal:" + grandtotal.getText());
		if(!grandtotal.getText().equals("Grand Totals (0 records)"))
		{
			LocalDate startdate = LocalDate.parse(fromedate.getAttribute("value"), DateTimeFormatter.ofPattern("M/d/yyyy"));
			LocalDate enddate = LocalDate.parse(todate.getAttribute("value"), DateTimeFormatter.ofPattern("M/d/yyyy"));
	        
			for(WebElement date : modifieddatelist ) {
				LocalDate modifieddate = LocalDate.parse(date.getText(), DateTimeFormatter.ofPattern("M/d/yyyy"));
				if (modifieddate.isBefore(startdate)||modifieddate.isAfter(enddate))
					return false;
			}
		}
		return true;
	}

	

}
