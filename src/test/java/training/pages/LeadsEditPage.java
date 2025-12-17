package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class LeadsEditPage extends BasePage {

	public LeadsEditPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement pagedesc;
	
	@FindBy(id="name_lastlea2")
	WebElement leadslastname;
	
	@FindBy(id="lea3")
	WebElement companyname;
	
	
	@FindBy(name="save")
	WebElement save;
	
	public void enterLastName(String lastname) {
		leadslastname.sendKeys(lastname);
	}
	
	public void enterCompanyName(String company) {
		companyname.sendKeys(company);
	}
	
	public void clickSave() {
		save.click();
	}
	public String validateLeadsEditPage() {
		return pagedesc.getText();
	}
	
	
	

}
