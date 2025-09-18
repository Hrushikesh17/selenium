package sampleLibrary;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelMultipleDataSample {

	public static void main(String[] args) throws Exception {
		FileInputStream fis = new FileInputStream("C:\\Users\\MAHESMITA\\Desktop\\Selenium/OrangeHrmTestData.xlsx");
		Workbook book = WorkbookFactory.create(fis);
		DataFormatter df=new DataFormatter();
		Sheet sh=book.getSheet("MultipleData");
		for(int i=1;i<=sh.getLastRowNum();i++) {
			Row r=sh.getRow(i);
			for(int j=0;j<=r.getLastCellNum();j++) {
				System.out.println(df.formatCellValue(r.getCell(j)));
			}
		}
	}

}
