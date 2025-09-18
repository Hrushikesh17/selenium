package sampleLibrary;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertiesSampleUtility {

	public static void main(String[] args) throws Exception {

		FileInputStream fis= new FileInputStream("C:\\Users\\MAHESMITA\\Desktop\\Selenium/OrangehrmCradentials.properties");
		Properties pobj=new Properties();
		pobj.load(fis);
		String url=pobj.getProperty("url");
		String username=pobj.getProperty("username");
		String password=pobj.getProperty("password");
		System.out.println(url);
		System.out.println(username);
		System.out.println(password);
	}

}
