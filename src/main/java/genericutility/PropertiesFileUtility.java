package genericutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class PropertiesFileUtility {

	
	public String toReaddatafrompropertiesFile(String key) throws Throwable {
		FileInputStream fis=new FileInputStream("./src/test/resources/commomdata.properties");
		Properties prop= new Properties();
		prop.load(fis);
		String  value = prop.getProperty(key);
		return value;
		}
}
