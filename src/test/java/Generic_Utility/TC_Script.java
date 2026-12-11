package Generic_Utility;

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

public class TC_Script {
	public static void main(String[] args) throws IOException {
		
		//Read Common Data From Properties File
		FileInputStream fis = new FileInputStream("C:\\Users\\Parag\\OneDrive\\Desktop\\TekPyramid\\vtiger.properties");
		Properties pObj = new Properties();
		pObj.load(fis);
		
		String BROWSER = pObj.getProperty("Browser");
		String URL = pObj.getProperty("url");
		String USERNAME = pObj.getProperty("username");
		String PASSWORD = pObj.getProperty("password");
		
		//Generate Random Number
		Random random = new Random();
		int randomInt = random.nextInt(1000);
		
		// Read TestScript Data From Excel File
        FileInputStream fis1 = new FileInputStream("C:\\Users\\Parag\\OneDrive\\Desktop\\TekPyramid\\Generic_Utility.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("org");
		Row row = sh.getRow(1);

		String orgName = row.getCell(2).toString() + randomInt;
		wb.close();
		
		WebDriver driver = null;

		if(BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}else if (BROWSER.equals("edge")) {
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
				
				// Verify Header Msg Expected Result
				String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				if(headerInfo.contains(orgName)) {
					System.out.println(orgName + "is created==PASS");
				}else {
					System.out.println(orgName + "is not created==PASS");
				}
				
				// Verify Header orgName info Expected Result
				String actOrgName = driver.findElement(By.id("//span[@id='dtlview_Organization Name']")).getText();
				if(actOrgName.equals(orgName)) {
					System.out.println(orgName + "is created==PASS");
				}else {
					System.out.println(orgName + "is not created==FAIL");
				}
				
				//Step 5 : logout
				
			
				
			    driver.quit();

		
		
		
	}

}
