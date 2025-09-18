package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * this is the pom class for DashBoard/Home page
 * 
 * @author MAHESMITA OJHa
 * @version 5.1.0
 */
public class HomePage {
	/*
	 * Declaration
	 */
	@FindBy(xpath = "//span[text()='Admin']")
	private WebElement admin;
	@FindBy(xpath = "//span[text()='PIM']")
	private WebElement pim;
	@FindBy(xpath = "//span[text()='Claim']")
	private WebElement claim;
	@FindBy(xpath = "//p[@class='oxd-userdropdown-name']")
	private WebElement logoutOption;
	@FindBy(xpath = "//a[text()='Logout']")
	private WebElement logoutBtn;

	public WebElement getAdmin() {
		return admin;
	}

	public WebElement getPim() {
		return pim;
	}

	public WebElement getClaim() {
		return claim;
	}

	public WebElement getLogoutOption() {
		return logoutOption;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}

	/*
	 * Initialization
	 */
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	/*
	 * Access Level
	 */
	public void clickOnAdmin() throws Exception {
		admin.click();
		Thread.sleep(2000);
	}

	public void clickOnPim() throws Exception {
		pim.click();
		Thread.sleep(2000);
	}

	public void clickOnClaim() throws Exception {
		claim.click();
		Thread.sleep(2000);
	}

	public void logout() throws Exception {
		logoutOption.click();
		Thread.sleep(2000);
		logoutBtn.click();
		Thread.sleep(2000);
	}

	public void clickOnAdminAngLogout() throws Exception {
		clickOnAdmin();
		Thread.sleep(2000);
		logout();
		

	}

	public void clickOnPimAngLogout() throws Exception {
		clickOnPim();
		Thread.sleep(2000);
		logout();
	}

	public void clickOnClaimAngLogout() throws Exception {
		clickOnClaim();
		Thread.sleep(2000);
		logout();
	}
}
