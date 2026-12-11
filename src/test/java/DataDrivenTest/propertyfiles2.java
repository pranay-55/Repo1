package DataDrivenTest;

import java.io.FileInputStream;

import java.io.IOException;

import java.util.Properties;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class propertyfiles2 {
	public static void main(String[] args) throws IOException 
	{
        FileInputStream fis = new FileInputStream("C:\\Users\\Parag\\OneDrive\\Desktop\\TekPyramid\\vtiger.properties");
		
		Properties pObj = new Properties();
		pObj.load(fis);
		
		String Browser = pObj.getProperty("Browser");
		String URL = pObj.getProperty("url");
		String USERNAME = pObj.getProperty("username");
		String PASSWORD = pObj.getProperty("password");
		
		
		Scanner s =new Scanner(System.in);
		System.out.println("Enter The Browser");
		String browser = s.next();
		
		WebDriver driver = null;

		if(browser.equals("chrome")) {
			driver = new ChromeDriver();
		}else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		}else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		}else {
			driver = new ChromeDriver();
		}
		
		
		driver.get(URL);
		
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		
	    driver.quit();
		 
		
		
	}

}
