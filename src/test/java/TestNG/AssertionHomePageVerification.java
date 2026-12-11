package TestNG;
import java.lang.reflect.Method;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
public class AssertionHomePageVerification {
@Test
public void HomepageTest(Method mtd) {
System.out.println(mtd.getName()+" Test Start");
String expTitle = "Home";
WebDriver driver = new ChromeDriver();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); 
driver.get("http://49.249.29.4:8888"); 
driver.findElement(By.name("user_name")).sendKeys("admin"); 
driver.findElement(By.name("user_password")).sendKeys("admin");
driver.findElement(By.id("submitButton")).click(); 
String ele = driver.findElement(By.xpath("//a[contains(text(),'Home')]")).getText(); 
//if (ele.trim().equals(expTitle)) 
//{ System.out.println("Home page is verified ===Pass");
//} else {
//System.out.println("Home page is not verified ===fail");
//} 
//hard Assert
Assert.assertEquals(ele, expTitle);
driver.close();
System.out.println(mtd.getName()+" Test end");
}

@Test
public void VerifyhomepageLogoTest(Method mtd) { System.out.println( mtd.getName()+ " Test Start");
WebDriver driver = new ChromeDriver();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); 
driver.get("http://49.249.29.4:8888"); 
driver.findElement(By.name("user_name")).sendKeys("admin"); 
driver.findElement(By.name("user_password")).sendKeys("admin"); 
driver.findElement(By.id("submitButton")).click();
boolean status = driver.findElement(By.xpath("//img[@alt='vtiger-crm-logo.gif']")).isEnabled();
//if (status == true) {
//System.out.println("Logo is verified ===Pass");
//} else {
//System.out.println("Logo is not verified ===fail");
//}
Assert.assertTrue(status);
driver.close();
System.out.println("Test end"); } 




}