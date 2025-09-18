package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * this is the pom class for Pim page
 * 
 * @author MAHESMITA OJHa
 * @version 5.1.0
 */
public class PimPage {
	@FindBy(xpath = "(//input[@placeholder='Type for hints...'])[1]")
	private WebElement username;

	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement empId;

	@FindBy(xpath = "(//input[@placeholder='Type for hints...'])[2]")
	private WebElement supName;

	@FindBy(xpath = "//button[text()=' Search ']")
	private WebElement search;

	public WebElement getUsername() {
		return username;
	}

	public WebElement getEmpId() {
		return empId;
	}

	public WebElement getSupName() {
		return supName;
	}

	public WebElement getSearch() {
		return search;
	}

	public PimPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void searchOperation(String uName, String eId, String sName) throws Exception {
		username.sendKeys(uName);
		Thread.sleep(2000);
		empId.sendKeys(eId);
		Thread.sleep(2000);
		supName.sendKeys(sName);
		Thread.sleep(2000);
		search.click();
	}

	public void searchOperation(String uName, String eId) throws Exception {
		username.sendKeys(uName);
		Thread.sleep(2000);
		empId.sendKeys(eId);
		Thread.sleep(2000);
		search.click();
	}

	public void searchOperation(String uName) throws Exception {
		username.sendKeys(uName);
		Thread.sleep(2000);
		search.click();
	}

}
