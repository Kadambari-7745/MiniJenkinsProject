package baseTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CharakHMS {
	
	
	WebDriver driver;
	
	
	@Test
	public void login() throws IOException {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("http://3.18.109.68/auth/login");
		
		File src = new File("/Users/kadambaridharkar/Downloads/CharakHMSLogin.xlsx");
		
		
		//load the file
		FileInputStream fis = new FileInputStream(src);
				
		//load workbook 
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
				
		//load sheet
		XSSFSheet sheet = workbook.getSheetAt(0);
		
		String id = sheet.getRow(0).getCell(0).getStringCellValue();
		
		String pass = sheet.getRow(1).getCell(0).getStringCellValue();
		
		
		driver.findElement(By.name("identity")).sendKeys(id);
		
		
		driver.findElement(By.xpath("/html/body/div[1]/div[2]/div/form/div[2]/input")).sendKeys(pass);
		
//		Set<String> windows= driver.getWindowHandles();
//		List<String> ls = new ArrayList(windows);
//		
//		driver.switchTo().window(ls.get(1));
	}
	
	
	

}
