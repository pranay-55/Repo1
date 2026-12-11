package comcast.crm.contactTest;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.comcast.crm.generic.databaseutility.DataBaseClassUtility;
import com.comcast.crm.objectrepository.ContactPage;
import com.comcast.crm.objectrepository.CreatNewContactPage;
import com.comcast.crm.objectrepository.Homepage;



public class CreateCountactWithSupportDateTest extends DataBaseClassUtility{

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
		
		
		 

		// verify expected result
		String headerinfo = cp.getAutualHeader().getText();
		if (headerinfo.contains(LastName)) {
			System.out.println(LastName + "is created  -PASS");
		} else {
			System.out.println(LastName + "is Not created  -FAIL");
		}

		// Verify the header org name is as expected
		String expextedOrgName = driver.findElement(By.className("dvHeaderText")).getText();

		if (expextedOrgName.equals(LastName)) {
			System.out.println(LastName + "is created  -PASS");
		} else {
			System.out.println(LastName + "is Not created  -FAIL");
		}
		 

	}
}
