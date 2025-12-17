package training.base;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import training.utilities.PropertiesFile;

public class BaseTest {
	
	protected PropertiesFile propertiesfile = new PropertiesFile();
	
	public WebDriver launchApplication() {
		
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();	
		driver.manage().window().maximize();
		String url = propertiesfile.getProperty("url");
		driver.get(url);
		
		return driver;
	}
}
