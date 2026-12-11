package com.comcast.crm.generic.databaseutility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.fileutility.JavaUtility;
import com.comcast.crm.generic.fileutility.UtilityClassObject;
import com.comcast.crm.generic.fileutility.WebDriverUtility;
import com.comcast.crm.objectrepository.Homepage;

import com.comcast.crm.objectrepository.LoginPageAssertion;


 
public class GenericBaseClass {
	
	public FileUtility futil=new FileUtility();
	public ExcelUtility eutil=new ExcelUtility();
	public JavaUtility jutil=new JavaUtility();
	public WebDriverUtility wutil=new WebDriverUtility();
	public WebDriver driver = null;
	
	

	@BeforeSuite(alwaysRun = true)
	public void confiBS() {
		System.out.println("----conntect to database, report config---");
		  
	}
	
	@Parameters("BROWSER")
	@BeforeClass(alwaysRun = true)
	public void configBC(@Optional String BROWSER) throws Throwable {
		System.out.println("Luanch the browser");
		if(BROWSER ==null || BROWSER.isEmpty()) {
			BROWSER = futil.getDataFromPropertiesFile("browser");
		}
		String URL = futil.getDataFromPropertiesFile("url");
		 	
		if (BROWSER.contains("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.contains("edge")) {
			driver = new EdgeDriver();
		} else if (BROWSER.contains("safari")) {
			driver = new SafariDriver();
		} else {
			driver = new ChromeDriver();
		}
		
		UtilityClassObject.setDriver(driver);
		
		wutil.implicitWait(UtilityClassObject.getDriver());
		wutil.maximizeTheBrowser(UtilityClassObject.getDriver());
		UtilityClassObject.getDriver().get(URL);
		

	}
	
	@BeforeMethod(alwaysRun = true)
	public void configBm() throws Throwable {
		 LoginPageAssertion lo=new LoginPageAssertion(UtilityClassObject.getDriver());
		 //String url = futil.getDataFromPropertiesFile("url");
		 String username = futil.getDataFromPropertiesFile("username");
		 String password = futil.getDataFromPropertiesFile("password");
		 lo.loginTo( username, password);
	}
	
	@AfterMethod (alwaysRun = true)
	public void confiBM() {
		System.out.println("----logout----");  
		Homepage hp=new Homepage(UtilityClassObject.getDriver());
		hp.logout();
	}
	
	@AfterClass(alwaysRun = true)
	public void confiAM() {
 		System.out.println("----logout----");  
		driver.quit();
	
	}
	
	@AfterSuite	(alwaysRun = true)
	public void confiAS() {
		System.out.println("----conntect to database, report config---");
		  
	}
	
	
	
}