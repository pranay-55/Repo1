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

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.fileutility.JavaUtility;
import com.comcast.crm.generic.fileutility.WebDriverUtility;
import com.comcast.crm.objectrepository.Homepage;
import com.comcast.crm.objectrepository.LoginPage;

public class DataBaseClassUtility {
	
	public FileUtility futil=new FileUtility();
	public ExcelUtility eutil=new ExcelUtility();
	public JavaUtility jutil=new JavaUtility();
	public WebDriverUtility wutil=new WebDriverUtility();
	public WebDriver driver = null;
	public static WebDriver sdriver = null;
	@BeforeSuite(groups = {"SmokeTest","regretionTest"})
	public void confiBS() {
		System.out.println("----conntect to database, report config---");
		  
	}
	
	//@Parameters("browser")
	@BeforeClass(groups = {"SmokeTest","regretionTest"})
	public void configBC() throws Throwable {
		System.out.println("Luanch the browser");
	//	String BROWSER = browser;
     	String BROWSER =		futil.getDataFromPropertiesFile("browser");
		 	
		if (BROWSER.contains("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.contains("edge")) {
			driver = new EdgeDriver();
		} else if (BROWSER.contains("safari")) {
			driver = new SafariDriver();
		} else {
			driver = new ChromeDriver();
		}

	}
	
	@BeforeMethod(groups = {"SmokeTest","regretionTest"})
	public void configBm() throws Throwable {
		 LoginPage lo=new LoginPage(driver);
		 String url = futil.getDataFromPropertiesFile("url");
		 String username = futil.getDataFromPropertiesFile("username");
		 String password = futil.getDataFromPropertiesFile("password");
		 lo.loginTo(url, username, password);
	}
	
	@AfterMethod (groups = {"SmokeTest","regretionTest"})
	public void confiBM() {
		System.out.println("----logout----");  
		Homepage hp=new Homepage(driver);
		hp.logout();
	}
	
	@AfterClass(groups = {"SmokeTest","regretionTest"})
	public void confiAM() {
 		System.out.println("----logout----");  
		driver.quit();
	
	}
	
	@AfterSuite	(groups = {"SmokeTest","regretionTest"})
	public void confiAS() {
		System.out.println("----conntect to database, report config---");
		  
	}
	
	
	
}