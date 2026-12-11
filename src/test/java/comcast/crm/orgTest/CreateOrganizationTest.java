package comcast.crm.orgTest;

import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.comcast.crm.generic.databaseutility.DataBaseClassUtility;
import com.comcast.crm.objectrepository.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepository.Homepage;
import com.comcast.crm.objectrepository.OrganizationInfoPage;
import com.comcast.crm.objectrepository.OrganizationsPage;



public class CreateOrganizationTest extends DataBaseClassUtility {

	@Test(groups = "SmokeTest")
	public void orgtest() throws Throwable{

		// Read the Test Data from the excel file
		String OrgName = eutil.getDataFromExcelFile("org", 1, 2) + jutil.getRandomNumber();

		Homepage hp = new Homepage(driver);
		hp.getOrgLink().click();

		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateNewOrgBtn().click();

		CreatingNewOrganizationPage norg = new CreatingNewOrganizationPage(driver);
		norg.getOrgName().sendKeys(OrgName);
		 
		norg.getSavebtn().click();

		OrganizationInfoPage oi = new OrganizationInfoPage(driver);
		String header = oi.getHeader().getText();
		if (header.contains(OrgName)) {
			System.out.println("pass");
		} else {
			System.out.println("fail");
		}

	}
	
	
	
	
	
	
	
	@Test(groups = "regretionTest")
	public void orgwithindustruytest() throws IOException{

		 
		
		 
		
		
		//Read the Test Data from the excel file
 		String OrgName = eutil.getDataFromExcelFile("org", 1, 2)+jutil.getRandomNumber();
 		String Industry = eutil.getDataFromExcelFile("org", 1,5);
		String Type=eutil.getDataFromExcelFile("org",1,6);
 

		Homepage hp = new Homepage(driver);
		hp.getOrgLink().click();

		
		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateNewOrgBtn().click();

		
		CreatingNewOrganizationPage norg = new CreatingNewOrganizationPage(driver);
		norg.getOrgName().sendKeys(OrgName);
		
		
		
		WebElement drop = norg.getIndustryDeopdown();
		wutil.selectDD(drop, Industry);
		 

		WebElement drop2 = norg.getTypedrop();     
        wutil.selectDD(drop2, Type );
        
		norg.getSavebtn().click();
		
		// verify expected result
		String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (headerinfo.contains(OrgName)) {
			System.out.println(OrgName+"is created  -PASS");
		}else {
			System.out.println(OrgName+"is Not created  -FAIL");
		}
		
		//Verify the header org name is as expected
		String expextedOrgName = driver.findElement(By.id("dtlview_Organization Name")).getText();
		 
		if (expextedOrgName.equals(OrgName)) {
			System.out.println(OrgName+"is created  -PASS");
		}else {
			System.out.println(OrgName+"is Not created  -FAIL");
		} 
	}
	
	
	 
}
