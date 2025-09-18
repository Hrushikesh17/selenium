package sampleRepo;

import org.testng.annotations.Test;

import ObjectRepository.HomePage;
import ObjectRepository.PimPage;
import genericLibOrUtility.BaseClass;
import genericLibOrUtility.ExcelUtility;

public class PI_01 extends BaseClass
{
	@Test//(groups = {"smoke"})
	public void  pimTestCaseOne() throws Exception{
		ExcelUtility EUTIL=new ExcelUtility();
		String EMPNAME=EUTIL.readSingleDataFromExcel("Pim", 1, 1);
		String EMPID=EUTIL.readSingleDataFromExcel("Pim", 1, 2);
		String SUPNAME=EUTIL.readSingleDataFromExcel("Pim", 1, 3);
		HomePage HP=new HomePage(driver);
		HP.clickOnPim();
		PimPage PP=new PimPage(driver);
		PP.searchOperation(EMPNAME, EMPID, SUPNAME);
		System.out.println("Pim test case execution successfull");
	}
}
