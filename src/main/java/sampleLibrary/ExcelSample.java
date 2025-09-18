package sampleLibrary;

import java.io.FileInputStream;


import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelSample {

	public static void main(String[] args) throws Exception {
		FileInputStream fis=new FileInputStream("C:\\Users\\MAHESMITA\\Desktop\\Selenium/OrangeHrmTestData.xlsx");
		Workbook w= WorkbookFactory.create(fis);
		Sheet sh=w.getSheet("Sample");
//		Row r=sh.getRow(0);
//		Cell c=r.getCell(1);
//		String value=c.getStringCellValue();
//		System.out.println(value);
		
		//CODE OPTIMIZATION
//		System.out.println(sh.getRow(0).getCell(1).getStringCellValue());
		
		DataFormatter df=new DataFormatter();
		String value=df.formatCellValue(sh.getRow(3).getCell(1));
		System.out.println(value);
	}

}
