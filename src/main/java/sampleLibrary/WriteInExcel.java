package sampleLibrary;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteInExcel {

	public static void main(String[] args) throws Exception {

		FileInputStream fis=new FileInputStream("C:\\Users\\MAHESMITA\\Desktop\\Selenium/OrangeHrmTestData.xlsx");
		Workbook book=WorkbookFactory.create(fis);
		Sheet sh=book.getSheet("Sample");
		sh.createRow(2).createCell(1).setCellValue("RAINING");
		FileOutputStream fos=new FileOutputStream("C:\\Users\\MAHESMITA\\Desktop\\Selenium/OrangeHrmTestData.xlsx");
		book.write(fos);
//		fos.flush();
	}
	

}
