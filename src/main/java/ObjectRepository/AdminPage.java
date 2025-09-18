package ObjectRepository;

/**
 * this is the pom class for Admin page
 * 
 * @author MAHESMITA OJHa
 * @version 5.1.0
 */


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPage {

	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement username;

	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	private WebElement empname;

	@FindBy(xpath = "//button[text()=' Search ']")
	private WebElement search;

	public WebElement getUsername() {
		return username;
	}

	public WebElement getEmpname() {
		return empname;
	}

	public WebElement getSearch() {
		return search;
	}

	public AdminPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void searchOpertion(String uName, String eName) throws Exception {
		username.sendKeys(uName);
		Thread.sleep(2000);
		empname.sendKeys(eName);
		Thread.sleep(2000);
		search.click();
	}

	public void searchOpertion(String uName) throws Exception {
		username.sendKeys(uName);
		Thread.sleep(2000);
		search.click();
	}

}
