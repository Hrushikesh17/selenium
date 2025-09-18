package practice;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadPopupWithoutInputTag {

	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/fileUpload/custom?sublist=1");
		Thread.sleep(4000);
		WebElement fileUploadEle=driver.findElement(By.xpath("//div[text()='Upload File']"));
		fileUploadEle.click();
		Thread.sleep(5000);
		StringSelection path=new StringSelection("C:\\Users\\Hrushikesh Pradhan\\Downloads\\hrushikeshprdhan testing.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(path, null);
		
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);

	}

}
