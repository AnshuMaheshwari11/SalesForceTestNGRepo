package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import training.base.BasePage;

public class OptyQuarterlySummaryPage extends BasePage {

	public OptyQuarterlySummaryPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//h1[@class='noSecondHeader pageType']")
	WebElement verifypage;
	
	
	@FindBy(id="quarter_q")
	WebElement range;
	
	
	@FindBy(id="open")
	WebElement status;
	
	public String validateIntervalCriteria() {
		Select intervaloption = new Select(range);
		return intervaloption.getFirstSelectedOption().getText();	
	}

	public String validateIncludeCriteria() {
		Select includeoption = new Select(status);
		String status = includeoption.getFirstSelectedOption().getText();	
		System.out.println("status: " + status);
		if(status.equals("Any"))
			return "All Opportunities";
		else if (status.equals("Open"))
			return "Open Opportunities";
		else if (status.equals("Closed"))
			return "Closed Opportunities";
		else 
			return "Closed/Won Opportunities";
	}
	
}
