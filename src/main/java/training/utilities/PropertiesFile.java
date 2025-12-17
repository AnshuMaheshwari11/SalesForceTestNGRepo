package training.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesFile {

	FileInputStream fileinputstream;
	
	public String getProperty(String key) {
		
		String workingdir = System.getProperty("user.dir");
		String filepath = workingdir + "/Properties/application.properties";
		try {
			fileinputstream = new FileInputStream(filepath);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Properties prop = new Properties();
		try {
			prop.load(fileinputstream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String value = prop.getProperty(key);
		
		return value;
		
	}
}
