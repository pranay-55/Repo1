package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class GetProductInfoTest {

	@Test(dataProvider = "getData")
	public void getProductInfoTest(String brandName , String productName) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in/");
		
		//Search Product
	    driver.findElement(By.id("twotabsearchtextbox")).sendKeys(brandName,Keys.ENTER);
	    
	    //Capture Product Info
	    String x ="//span[text()='"+productName+"']/../../../../div[3]/div[1]/div/div[1]/div[1]/div/a/span/span[2]/span[2]";
	    String price = driver.findElement(By.xpath(x)).getText();
	    System.out.println(price);
	    
	    driver.quit();
	}	
	    @DataProvider
		public Object[][] getData(){
	    	
	    	
			Object[][] objArr = new Object[3][2];
			objArr[0][0] = "iphone";
			objArr[0][1] = "iPhone 18 Pro (256 GB) - Silver";
			
			objArr[1][0] = "iphone";
			objArr[1][1] = "iPhone 18 Pro (1 TB) - Burgundy";
			
			objArr[2][0] = "iphone";
			objArr[2][1] = "iPhone Duo (256 GB) - Night Sky";
			
			return objArr;
	}

}
