package genericLibOrUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * this is the generic class for Excel Sheet connection
 * 
 * @author MAHESMITA
 * @version 5.1.0
 * 
 */
public class ExcelUtility {
	/**
	 * this is generic method to read single data from excel
	 * 
	 * @param sheetName
	 * @param rowNum
	 * @param cellNum
	 * @return
	 * @throws Exception
	 */
	public String readSingleDataFromExcel(String sheetName, int rowNum, int cellNum) throws Exception {
		FileInputStream fis = new FileInputStream(IconstantUtility.excelPath);
		Workbook book = WorkbookFactory.create(fis);
		Sheet sh = book.getSheet(sheetName);
		DataFormatter df = new DataFormatter();
		return df.formatCellValue(sh.getRow(rowNum).getCell(cellNum));
	}

	/**
	 * this is a generic method to read multiple data from Excel sheet
	 * 
	 * @param sheetName
	 * @param firstRowNum
	 * @param firstCellNum
	 * @throws Exception
	 */
	public void readMultipleDataFromExcel(String sheetName, int firstRowNum, int firstCellNum) throws Exception {
		FileInputStream fis = new FileInputStream(IconstantUtility.excelPath);
		Workbook book = WorkbookFactory.create(fis);
		DataFormatter df = new DataFormatter();
		Sheet sh = book.getSheet(sheetName);
		for (int i = firstRowNum; i <= sh.getLastRowNum(); i++) {
			Row r = sh.getRow(i);
			for (int j = firstCellNum; j <= r.getLastCellNum(); j++) {
				System.out.println(df.formatCellValue(r.getCell(j)));
			}
		}
	}
	
	public void sendDataToExcel(String sheetName,int rowNum,int cellNum,String data) throws Exception {
		
		FileInputStream fis=new FileInputStream(IconstantUtility.excelPath);
		Workbook book=WorkbookFactory.create(fis);
		Sheet sh=book.getSheet(sheetName);
		sh.createRow(rowNum).createCell(cellNum).setCellValue(data);
		FileOutputStream fos=new FileOutputStream(IconstantUtility.excelPath);
		book.write(fos);
	  //\\	fos.flush(); //optional
		
	}
	
}
