package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class LeadsDetailsPage extends BasePage {

	public LeadsDetailsPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement pagedesc;
	
	@FindBy(id="lea2_ileinner")
	WebElement verifyleadsname;
	
	@FindBy(id="lea3_ileinner")
	WebElement verifycompanyname;
	
	public String validateNewLeadPage() {
		return pagedesc.getText();
	}
	
	public String validateLeadsName() {
		return verifyleadsname.getText();
	}
	
	public String validateCompanyName() {
		return verifycompanyname.getText();
	}

}
