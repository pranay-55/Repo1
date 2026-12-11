package DataDrivenTest;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelRead {
	public static void main(String[] args) throws Throwable, IOException {
		// step 1 : get the Excel path location & java object of the physical Excelfile
		FileInputStream fis = new FileInputStream("C:\\Users\\Parag\\OneDrive\\Desktop\\TekPyramid\\ReadExcel.xlsx");
		
		// step 2 : open WorkBook in read Mode
		Workbook wb = WorkbookFactory.create(fis);
		
		// step 3 : get the control of the "org" sheet
		Sheet sh = wb.getSheet("org");
		
		// step 4 : get the control of the "1st" Row
		Row row = sh.getRow(1);
		
//		// step 5 : get the control of the "2nd" cell & read the String data
//		Cell cel = row.getCell(2);
//		String data = cel.getStringCellValue();
//		System.out.println(data);
		
		// Optimise 5th Step
		String data = row.getCell(3).getStringCellValue();
		System.out.println(data);
		
		// step 6 : Close the WorkBook
		wb.close();
	}

}
