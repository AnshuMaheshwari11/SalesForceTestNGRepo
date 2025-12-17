package training.utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenShot {

	TakesScreenshot takescreenshot;
	
	public ScreenShot(WebDriver driver){
		takescreenshot = (TakesScreenshot)driver;
	}
	
	public void getScreenShot(String filename) {
		
		File srcfile = takescreenshot.getScreenshotAs(OutputType.FILE);
				
		String workingdir = System.getProperty("user.dir");
		String destfilepath = workingdir + "/screenshots/automationresult_" + filename + ".png";
		File destfile = new File(destfilepath);
		
		try {
			FileUtils.copyFile(srcfile, destfile);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
