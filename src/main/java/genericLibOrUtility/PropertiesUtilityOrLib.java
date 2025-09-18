package genericLibOrUtility;

import java.io.FileInputStream;
import java.util.Properties;
/**
 * this class is to read data from properties
 * @author Hrushikesh
 * @version 5.1.0
 */
public class PropertiesUtilityOrLib {
	/**
	 * this is a generic method to read data from properties
	 * @param data
	 * @return
	 * @throws Exception
	 */
	public String readDataFromProperties(String data) throws Exception {
		FileInputStream fis= new FileInputStream(IconstantUtility.propertiesPath);
		Properties pobj=new Properties();
		pobj.load(fis);
		return pobj.getProperty(data);

	}
}
