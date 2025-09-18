package sampleRepo;


import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ObjectRepository.AdminPage;
import ObjectRepository.HomePage;
import genericLibOrUtility.BaseClass;
import genericLibOrUtility.ExcelUtility;
@Listeners(genericLibOrUtility.ListenersImplementation.class)
public class AD_01 extends BaseClass {

	@Test(retryAnalyzer = genericLibOrUtility.RetryAnalyzerImplementationClass.class)//(groups = {"regression"})
	public void adminTestcaseOne() throws Exception {
		ExcelUtility EUTIL=new ExcelUtility();
		String USERNAME=EUTIL.readSingleDataFromExcel("Admin", 1, 1);
		String EMPNAME=EUTIL.readSingleDataFromExcel("Admin", 1, 2);
		HomePage HP=new HomePage(driver);
		HP.clickOnAdmin();
		AdminPage AP=new AdminPage(driver);
		AP.searchOpertion(USERNAME, EMPNAME);
		System.out.println("Admin module execution successfull");
	}
}
