package baseTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class ReadExcel {
	
	WebDriver driver;
	
	
	@Test
	public void DataRead() throws IOException {
		
		//path of excel file
		File src = new File("/Users/kadambaridharkar/Downloads/ReadExcel.xlsx");
		
		//load the file
		FileInputStream fis = new FileInputStream(src);
		
		//load workbook 
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		
		//load sheet
		XSSFSheet sheet = workbook.getSheetAt(0);
		
		//print name of sheet
		System.out.println("Sheet Name :"+ sheet.getSheetName() );
		
		//read data from row
		System.out.println(sheet.getRow(1).getCell(1).getStringCellValue());
		
		System.out.println(sheet.getRow(2).getCell(1).getStringCellValue());

		System.out.println(sheet.getRow(3).getCell(1).getStringCellValue());

		System.out.println(sheet.getRow(4).getCell(1).getStringCellValue());

		//print total number of rows
		System.out.println("number of rows: "+sheet.getPhysicalNumberOfRows());
		
		//print total number of colums
		System.out.println("Number of colums: "+sheet.getRow(0).getPhysicalNumberOfCells());


		
	}

}
