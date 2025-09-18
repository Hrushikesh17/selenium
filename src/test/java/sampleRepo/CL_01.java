package sampleRepo;

import org.testng.annotations.Test;

import ObjectRepository.AdminPage;
import ObjectRepository.ClaimPage;
import ObjectRepository.HomePage;
import genericLibOrUtility.BaseClass;
import genericLibOrUtility.ExcelUtility;

public class CL_01 extends BaseClass {

	@Test//(groups = {"regression","smoke"})
	public void adminTestcaseOne() throws Exception {
		ExcelUtility EUTIL=new ExcelUtility();
		String EMPNAME=EUTIL.readSingleDataFromExcel("Claim", 1, 1);
		String REFID=EUTIL.readSingleDataFromExcel("Claim", 1, 2);
		HomePage HP=new HomePage(driver);
		HP.clickOnClaim();
		ClaimPage CP=new ClaimPage(driver);
		CP.searchOpertaion(EMPNAME, REFID);
		System.out.println("Claim module execution successfull");
	}
}
