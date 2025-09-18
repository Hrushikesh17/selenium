package genericLibOrUtility;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class SeleniumUtility {

	/**
	 * this id a generic method to perform maximize operation
	 * 
	 * @param driver
	 */
	public void maximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}

	/**
	 * this id a generic method to perform implicitly wait operation
	 * 
	 * @param driver
	 * @param num
	 */
	public void implicitWait(WebDriver driver, int num) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(num));
	}

	// Select class methods
	/**
	 * this is a method to select option by index
	 * 
	 * @param element
	 * @param index
	 */
	public void dropDownHandleByIndex(WebElement element, int index) {
		Select s = new Select(element);
		s.selectByIndex(index);

	}

	/**
	 * this is a generic method to select option by visible text
	 * 
	 * @param element
	 * @param text
	 */
	public void dropDownHandleByVisibleText(WebElement element, String text) {
		Select s = new Select(element);
		s.selectByVisibleText(text);

	}

	/**
	 * this is a generic method to select option by option value
	 * 
	 * @param element
	 * @param value
	 */
	public void dropDownHandleByValue(WebElement element, String value) {
		Select s = new Select(element);
		s.selectByValue(value);

	}

	/**
	 * this is a method to de-select option by index
	 * 
	 * @param element
	 * @param index
	 */
	public void dropDownDeselectByIndex(WebElement element, int index) {
		Select s = new Select(element);
		s.deselectByIndex(index);

	}

	/**
	 * this is a generic method to de-select option by visible text
	 * 
	 * @param element
	 * @param text
	 */
	public void dropDownDeselectByVisibleText(WebElement element, String text) {
		Select s = new Select(element);
		s.deselectByVisibleText(text);

	}

	/**
	 * this is a generic method to de-select option by option value
	 * 
	 * @param element
	 * @param value
	 */
	public void dropDownDeselectByValue(WebElement element, String value) {
		Select s = new Select(element);
		s.deselectByValue(value);

	}

	/**
	 * this is a generic method to de-select all option from multi-selected drop
	 * down
	 * 
	 * @param element
	 * 
	 */
	public void dropDownDeselectAll(WebElement element) {
		Select s = new Select(element);
		s.deselectAll();
		;

	}

	// Actions class methods

	/**
	 * this method use perform function
	 * 
	 * @param driver
	 */
	public void performMouseAction(WebDriver driver) {
		Actions act = new Actions(driver);
		act.perform();
	}

	/**
	 * this is a generic method to move to a particular element
	 * 
	 * @param driver
	 * @param element
	 */
	public void moveTowardsAnElement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element);
	}

	/**
	 * this is a generic method to scroll to a particular element
	 * 
	 * @param driver
	 * @param element
	 */
	public void scrollToAnElement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.scrollToElement(element);
	}

	/**
	 * this is a generic method to perform drag and drop
	 * 
	 * @param driver
	 * @param src
	 * @param target
	 */
	public void dragAndDropElement(WebDriver driver, WebElement src, WebElement target) {
		Actions act = new Actions(driver);
		act.dragAndDrop(src, target);
	}

	/**
	 * this is a generic method to handle the slider
	 * 
	 * @param driver
	 * @param element
	 * @param x
	 * @param y
	 */
	public void sliderHandling(WebDriver driver, WebElement element, int x, int y) {
		Actions act = new Actions(driver);
		act.dragAndDropBy(element, x, y);
	}

	// Alert pop-up handling methods

	/**
	 * this is a method to accept alert pop up
	 * 
	 * @param driver
	 */
	public void acceptAlert(WebDriver driver) {
		Alert a = driver.switchTo().alert();
		a.accept();
	}

	/**
	 * this is a method to decline alert pop up
	 * 
	 * @param driver
	 */
	public void declineAlert(WebDriver driver) {
		Alert a = driver.switchTo().alert();
		a.dismiss();
	}

	/**
	 * this is a method to fetch text from alert pop up
	 * 
	 * @param driver
	 */
	public String fetchTextFromAlert(WebDriver driver) {
		Alert a = driver.switchTo().alert();
		return a.getText();
	}

	/**
	 * 
	 * this is a method to pass message to alert pop up
	 * 
	 * @param driver
	 * @param data
	 */
	public void sendDataToAlert(WebDriver driver, String data) {
		Alert a = driver.switchTo().alert();
		a.sendKeys(data);
	}

	public void captureScreenshot(WebDriver driver, String testCaseName) throws Exception {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(".\\ScreenshotsFolder\\" + testCaseName + ".png");
		Files.copy(src, dest);

	}

}
