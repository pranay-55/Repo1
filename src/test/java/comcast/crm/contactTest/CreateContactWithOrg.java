package comcast.crm.contactTest;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.comcast.crm.generic.databaseutility.DataBaseClassUtility;
import com.comcast.crm.objectrepository.ContactPage;
import com.comcast.crm.objectrepository.ContactPopupPage;
import com.comcast.crm.objectrepository.CreatNewContactPage;
import com.comcast.crm.objectrepository.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepository.Homepage;
import com.comcast.crm.objectrepository.OrganizationsPage;

public class CreateContactWithOrg extends DataBaseClassUtility{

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

		// verify expected result
		String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (headerinfo.contains(OrgName)) {
			System.out.println(OrgName + "is created  -PASS");
		} else {
			System.out.println(OrgName + "is Not created  -FAIL");
		}

		hp.getContactLink().click();
		
		ContactPage cp= new ContactPage(driver);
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

}

