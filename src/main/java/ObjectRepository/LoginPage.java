package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * this is the pom class for login page
 * @author MAHESMITA OJHa
 * @version 5.1.0
 */
public class LoginPage {
	/*
	 * Declaration
	 */
	@FindBy(xpath = "//input[@placeholder='Username']")
	private WebElement username;
	@FindBy(xpath = "//input[@placeholder='Password']")
	private WebElement password;
	@FindBy(xpath = "//button[text()=' Login ']")
	private WebElement loginBtn;
	
	
	public WebElement getUsername() {
		return username;
	}
	public WebElement getPassword() {
		return password;
	}
	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	/*
	 * Initialization
	 */
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	/*
	 * Access level
	 */
	public void loginOperation(String name, String pswrd) throws Exception {
		username.sendKeys(name);
		Thread.sleep(2000);
		password.sendKeys(pswrd);
		Thread.sleep(2000);
		loginBtn.click();
	}
}
