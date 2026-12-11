
package DataDrivenTest;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class ExcelAssignmentRandomNo {
	public static void main(String[] args) throws Throwable 
	{
		// Read Common Data From Properties File
        FileInputStream fis = new FileInputStream("C:\\Users\\Parag\\OneDrive\\Desktop\\TekPyramid\\vtiger.properties");
		
		Properties pObj = new Properties();
		pObj.load(fis);
		
		String Browser = pObj.getProperty("Browser");
		String URL = pObj.getProperty("url");
		String USERNAME = pObj.getProperty("username");
		
		//Generate Random Number
		Random random = new Random();
		String PASSWORD = pObj.getProperty("password");
		int randomInt = random.nextInt(1000);
		
		// Read TestScript Data From Excel File
        FileInputStream fis1 = new FileInputStream("C:\\Users\\Parag\\OneDrive\\Desktop\\TekPyramid\\ReadExcel.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("org");
		Row row = sh.getRow(1);

		String orgName = row.getCell(2).toString() + randomInt;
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
		
		//Step 1 : Login to App
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URL);
		
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		
		//Step 2 : Navigate to Organization Module
		driver.findElement(By.linkText("Organizations")).click();
		
		//Step 3 : Click on "Create Organization" Button
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		
		//Step 4 : Enter All The Details & Create New Organization
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		//Step 5 : logout
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
		driver.findElement(By.linkText("Sign Out")).click();
		
	    driver.quit();
		 
		
		
	}

}
