package training.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

	protected WebDriver driver;
	Actions action;
	
	public BasePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		action = new Actions(driver);
		
	}
	
	public void close() {
		driver.close();
		driver = null;
	}
	
	public void waitForElement(WebElement element, int time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void waitForElementToLocate(By locator, int time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public void waitForElementToClickable(WebElement element, int time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public void waitForElementWithText(WebElement element, int time, String text) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		wait.until(ExpectedConditions.textToBePresentInElement(element, text));
	}
	public void hoverToElement(WebElement element) {
		action.moveToElement(element).build().perform();
	}
	
	public void moveElement(WebElement element,int xoffset, int yoffset) {
		action.clickAndHold(element).moveByOffset(xoffset,yoffset).release().build().perform();
	}
	
	public void switchToFrameElement(WebElement element) {
		driver.switchTo().frame(element);
	}
	
	public void switchToDefaultContent() {
		driver.switchTo().defaultContent();
	}
	
	public String getPageTitle() {
		return driver.getTitle();
	}
	
}
