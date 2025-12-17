package training.pages;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import training.base.BasePage;

public class CalenderNewEventPage extends BasePage {

	public CalenderNewEventPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement pagedesc;
	
	@FindBy(xpath="//input[@id='evt5']/following-sibling::a[1]")
	WebElement subjectsearchicon;
	
	@FindBy(xpath="//li/a")
	List<WebElement> sublist;
	
	@FindBy(id="EndDateTime_time")
	WebElement endtime;
	
	@FindBy(xpath="//div[@id='simpleTimePicker']/div")
	List<WebElement> timepickerlist;
	
	@FindBy(id="IsRecurrence")
	WebElement isreccurance;
	
	@FindBy(id="rectypeftw")
	WebElement recurweekly;
	
	@FindBy(id="wi")
	WebElement weeklyfreqoccur;
	
	@FindBy(xpath="//div[@id='w']/div[2]/input")
	List<WebElement> weekdays;
	
	@FindBy(xpath="//div[@id='w']/div[2]/input")
	List<WebElement> weekdayslabel;
	
	@FindBy(id="RecurrenceEndDateOnly")
	WebElement recurenddate;
	
	@FindBy(id="calMonthPicker")
	WebElement monthdropdown;
	
	@FindBy(id="calYearPicker")
	WebElement yeardropdown;
	
	@FindBy(xpath="//tr[@class='calRow']/td")
	List<WebElement> caldates;
	
	@FindBy(id="reminder_select_check")
	WebElement remindercheck;
	
	@FindBy(name="save")
	WebElement savebutton;
	
	public void clickSubjectSearchIcon() {
		subjectsearchicon.click();
	}
	
	public void selectSubject(String subject) {
		String parent = driver.getWindowHandle();
		
		for(String windowhandle : driver.getWindowHandles()) {
			if(!windowhandle.equals(parent))
				driver.switchTo().window(windowhandle);
		}
		
		for(WebElement item : sublist) {
			if(item.getText().contains(subject)){
				item.click();
				break;
			}	
		}
		driver.switchTo().window(parent);
	}
	
	public void clickEndTime() {
		endtime.click();
	}
	
	public void selectEndTimefromTimePicker(String endtime) {
		for(WebElement picktime : timepickerlist) {
			if(picktime.getText().equalsIgnoreCase(endtime)){
				picktime.click();
				break;
			}
		}	
	}
	
	public void checkRecurringSeriesCheckbox() {
		if(!isreccurance.isSelected())
		 isreccurance.click();
	}
	
	public void clickWeeklyFrequency() {
		if(!recurweekly.isSelected())
			 recurweekly.click();
	}
	
	public void clickRecurranceEndDate() {
		recurenddate.click();
	}
	
	public void selectMonth(LocalDate enddate) {
		String month = enddate.getMonth().getDisplayName(TextStyle.FULL_STANDALONE, Locale.ENGLISH);
		Select option = new Select(monthdropdown);
		  option.selectByVisibleText(month);
	}
	
	public void selectYear(LocalDate enddate) {
		Integer year = enddate.getYear();
		Select option = new Select(yeardropdown);
		  option.selectByVisibleText(year.toString());
	}
	
	public void selectDay(LocalDate enddate) {
		Integer day = enddate.getDayOfMonth();
		for(WebElement date : caldates) {
			  if(date.getText().equals(day.toString())) {
				  date.click();
			  	  break;
			  }
		}
	}
	
	public void clickSaveButton() {
		remindercheck.sendKeys("0");
		savebutton.click();
	}
	
	public String validateCalNewEventPage() {
		return pagedesc.getText();
	}
	
	public String validateFrequencyOccurance() {
		return weeklyfreqoccur.getAttribute("value");
	}

	public String validateWeekDaySelected() {
		for(WebElement day: weekdays) {
			if(day.isSelected())
				return day.findElement(By.xpath("//following-sibling::label")).getText();
		}
		return null;
	}
	
	
	
	
}
