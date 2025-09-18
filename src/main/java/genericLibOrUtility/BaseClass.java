package genericLibOrUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

import ObjectRepository.HomePage;
import ObjectRepository.LoginPage;

public class BaseClass {
	public static WebDriver driver=null;
	PropertiesUtilityOrLib PUTIL=new PropertiesUtilityOrLib();
	SeleniumUtility SUTIL=new SeleniumUtility();
	
	@BeforeSuite(alwaysRun = true)
	public void establishDBConnection() {
		System.out.println("DB Connection Successfull");
	}
	
	@BeforeClass(alwaysRun = true)
	public void launchBrowser() throws Exception {

		System.setProperty("webdriver.chrome.driver","C:\\Users\\MAHESMITA\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver=new ChromeDriver();
		SUTIL.maximizeWindow(driver);
		SUTIL.implicitWait(driver, 10);
		driver.get(PUTIL.readDataFromProperties("url"));
		System.out.println("Browser launched Successfully");
	}
	
	@BeforeMethod(alwaysRun = true)
	public void loginFunction() throws Exception {
		LoginPage LP=new LoginPage(driver);
		LP.loginOperation(PUTIL.readDataFromProperties("username"), PUTIL.readDataFromProperties("password"));
		Thread.sleep(3000);
		System.out.println("login successfull");
	}
	
	@AfterMethod(alwaysRun = true)
	public void logOutFunction() throws Exception {
		HomePage HP=new HomePage(driver);
		HP.logout();
		System.out.println("Logout successfull");
	}
	@AfterClass(alwaysRun = true)
	public void closeBrowser() {
		driver.quit();
		System.out.println("Browser closed");
	}
	@AfterSuite(alwaysRun = true)
	public void closeDBConnection() {
		System.out.println("DB connection closed");
	}
}
