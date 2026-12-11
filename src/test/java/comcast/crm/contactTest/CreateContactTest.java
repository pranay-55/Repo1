package comcast.crm.contactTest;


import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.comcast.crm.generic.databaseutility.DataBaseClassUtility;
import com.comcast.crm.objectrepository.ContactPage;
import com.comcast.crm.objectrepository.ContactPopupPage;
import com.comcast.crm.objectrepository.CreatNewContactPage;
import com.comcast.crm.objectrepository.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepository.Homepage;
import com.comcast.crm.objectrepository.OrganizationsPage;

 @Listeners(GenericListnerUtility.ListenersSir.class)
public class CreateContactTest extends DataBaseClassUtility{

	@Test(groups = "SmokeTest", retryAnalyzer = GenericListnerUtility.RetryAnalyzer.class )
	public void createcontest() throws Throwable {

		// Read the Test Data from the excel file
		String LastName = eutil.getDataFromExcelFile("org", 1, 3) + jutil.getRandomNumber();
		
		Homepage hp=new com.comcast.crm.objectrepository.Homepage(driver);
		hp.getContactLink().click();
		
		ContactPage cp= new com.comcast.crm.objectrepository.ContactPage(driver);
		cp.getCreateNewContactBtn().click();

		CreatNewContactPage  ncp= new  CreatNewContactPage(driver); 
		ncp.getLastName().sendKeys(LastName);
		ncp.getSavebtn().click(); 
		 

		// verify expected result
		//String actualHeader = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		String actualHeader = cp.getAutualHeader().getText();
		boolean status = actualHeader.contains(LastName); 
		Assert.assertEquals(status, true);

		// Verify the header org name is as expected
		//String expextedOrgName = driver.findElement(By.id("dtlview_Last Name")).getText();
		String expextedOrgName = cp.getExpectedOrName().getText();
		SoftAssert softass=new SoftAssert();
		softass.assertEquals(expextedOrgName, LastName);

		 
   
	}
 	
	@Test(groups = "regretionTest")
	public void createcontestwithorg() throws Throwable {

		

		// Read the Test Data from the excel file
		String LastName = eutil.getDataFromExcelFile("org", 1, 3) + jutil.getRandomNumber();
		String OrgName = eutil.getDataFromExcelFile("org", 1,2)+jutil.getRandomNumber();
		String SearchIn = eutil.getDataFromExcelFile("org", 1,7);

		 
		Homepage hp = new Homepage(driver);
		hp.getOrgLink().click();

		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateNewOrgBtn().click();

		CreatingNewOrganizationPage norg = new CreatingNewOrganizationPage(driver);
		norg.getOrgName().sendKeys(OrgName);
		 
		norg.getSavebtn().click(); 

		ContactPage cp= new ContactPage(driver);
		
		// verify expected result
		//String actualHeader = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		String actualHeader = cp.getAutualHeader().getText();
 		boolean status = actualHeader.contains(OrgName); 
 
		Assert.assertEquals(status, true);
		 
		
		hp.getContactLink().click();
		
		
		cp.getCreateNewContactBtn().click();

		CreatNewContactPage ncp= new CreatNewContactPage(driver); 
		ncp.getLastName().sendKeys(LastName);
		
		ncp.getSelectOrg().click();
		 
		String currentwin = driver.getWindowHandle();
		Set<String> winIds = driver.getWindowHandles();
		 
		for (String win : winIds) {
 
			if (!win.equals(currentwin) ) {
				driver.switchTo().window(win);
				System.out.println("switc to pass");
				break;
				
			}
		} 
		
		ContactPopupPage conPopup=new ContactPopupPage(driver);
		conPopup.getSearchField().sendKeys(OrgName);
		WebElement drop = conPopup.getSelectSearch();
		wutil.selectDD(drop, SearchIn);
		conPopup.getSearchBtn().click();
		
		driver.findElement(By.xpath("//a[text()='"+OrgName+"']"));
		
		driver.switchTo().window(currentwin);
		
		
		ncp.getSavebtn().click();  

		 
	}
	
	
	@Test(groups = "regretionTest")
	public void createContestwithSupportDate() throws Throwable {

		String LastName = eutil.getDataFromExcelFile("org", 1, 3) + jutil.getRandomNumber();
		
		Homepage hp=new Homepage(driver);
		hp.getContactLink().click();
		
		ContactPage cp= new ContactPage(driver);
		cp.getCreateNewContactBtn().click();

		CreatNewContactPage ncp= new CreatNewContactPage(driver); 
		ncp.getLastName().sendKeys(LastName);
		
		String startDate = jutil.getSystemDate();
		String endDate=jutil.getRequiredDateYYYYDDMM(30);
		
		ncp.getStartDate().clear();
		ncp.getStartDate().sendKeys(startDate);;
		ncp.getEndDate().clear();
		ncp.getEndDate().sendKeys(endDate);
 
		 ncp.getSavebtn().click(); 
		
		
		 

		 //String actualHeader = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		 String actualHeader = cp.getAutualHeader().getText();
			boolean status = actualHeader.contains(LastName); 
			Assert.assertEquals(status, true);

			// Verify the header org name is as expected
			//String expextedOrgName = driver.findElement(By.id("dtlview_Last Name")).getText();
			String expextedOrgName = cp.getExpectedOrName().getText(); 
			SoftAssert softass=new SoftAssert();
			softass.assertEquals(expextedOrgName, LastName);
		 

	}
	
}
