package sampleRepo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericLibOrUtility.PropertiesUtilityOrLib;


public class Sample_TC_01 {

	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\MAHESMITA\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		PropertiesUtilityOrLib pUtil=new PropertiesUtilityOrLib();
		String url=pUtil.readDataFromProperties("url");
		String username=pUtil.readDataFromProperties("username");
		String password=pUtil.readDataFromProperties("password");
		driver.get(url);
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(username, Keys.TAB, password, Keys.ENTER);
	}

}
