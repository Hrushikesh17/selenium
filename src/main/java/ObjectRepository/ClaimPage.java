package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * this is the pom class for Claim page
 * 
 * @author MAHESMITA OJHa
 * @version 5.1.0
 */
public class ClaimPage {

	@FindBy(xpath = "(//input[@placeholder='Type for hints...'])[1]")
	private WebElement empname;

	@FindBy(xpath = "(//input[@placeholder='Type for hints...'])[2]")
	private WebElement refId;

	@FindBy(xpath = "//button[text()=' Search ']")
	private WebElement search;

	public WebElement getEmpname() {
		return empname;
	}

	public WebElement getRefId() {
		return refId;
	}

	public WebElement getSearch() {
		return search;
	}

	public ClaimPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	public void searchOpertaion(String eName,String rId) throws Exception {
		empname.sendKeys(eName);
		Thread.sleep(2000);
		refId.sendKeys(rId);
		Thread.sleep(2000);
		search.click();
	}
	public void searchOpertaion(String eName) throws Exception {
		empname.sendKeys(eName);
		Thread.sleep(2000);
		search.click();
	}
	
}
