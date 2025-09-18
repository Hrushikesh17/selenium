package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadPopupWithInputTag {

	public static void main(String[] args) throws Exception {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/fileUpload?sublist=0");
		Thread.sleep(4000);
		driver.findElement(By.xpath("//input[@id='fileInput']")).sendKeys("C:\\Users\\Hrushikesh Pradhan\\Downloads\\hrushikeshprdhan testing.pdf");
	}

}
