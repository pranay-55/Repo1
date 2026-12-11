package Task;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class RedBus {
	 public static void main(String[] args) throws Throwable {
		 FileInputStream fis = new FileInputStream("C:\\Users\\Parag\\OneDrive\\Desktop\\TekPyramid\\redbus.propertiess");
			
			Properties pObj = new Properties();
			pObj.load(fis);
			
			String Browser = pObj.getProperty("Browser");
			String URL = pObj.getProperty("url");
			
			
			 FileInputStream fis1 = new FileInputStream("C:\\Users\\Parag\\OneDrive\\Desktop\\TekPyramid\\redbusdata.xlsx");
				Workbook wb = WorkbookFactory.create(fis1);
				Sheet sh = wb.getSheet("Journey");
				Row row = sh.getRow(1);

				String orgName = row.getCell(1).toString();
				
				wb.close();
				
					
				WebDriver driver = null;

				if(Browser.equals("chrome")) {
					driver = new ChromeDriver();
				}else if (Browser.equals("firefox")) {
					driver = new FirefoxDriver();
				}else if (Browser.equals("edge")) {
					driver = new EdgeDriver();
				}else {
					driver = new ChromeDriver();
				}
				
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				driver.get(URL);
				

				driver.findElement(By.xpath("//div[@class='placeHolderContainer___9aa9d2']")).sendKeys();
				driver.findElement(By.xpath("")).sendKeys();
				
	}
}
