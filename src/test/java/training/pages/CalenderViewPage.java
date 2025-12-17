package training.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class CalenderViewPage extends BasePage {

	public CalenderViewPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(className="pageType")
	WebElement pagetype;

	@FindBy(xpath="//div[contains(@class,'hourRowLabel timeCellDnD evenHour')]/a")
	List<WebElement> hourlist;
	
	@FindBy(xpath="//div[contains(@class, 'hourRowDnD even')]")
	List<WebElement> eventblock;
	
	@FindBy(xpath="//span[@class='dwmIcons']/a[3]")
	WebElement monthview;

	@FindBy(xpath="//td[@class='calToday']/div[2]/a")
	WebElement caltoday;
	
	public String validateCalenderViewPage() {
		return pagetype.getText();
	}
	
	public void clickStartHourforEvent(String starttime) {
		for(WebElement hr : hourlist) {
			if(hr.getText().contains(starttime)) {
				hr.click();
				break;
			}
		}
	}
	
	public String validateEventBlock(String starttime) {
		for(int idx=0; idx<hourlist.size(); idx++) {
			if(hourlist.get(idx).getText().contains(starttime)) {
				System.out.println("idx:" + idx);
				return eventblock.get(idx).findElement(By.xpath("//a/span")).getText();
			}
		}
		return null;
	}
	
	public String validateRecurringEventBlock() {
		return caltoday.getText();
	}
	
}
