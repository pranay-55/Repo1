package TestNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderCreateContact_DP_Test {

	@Test(dataProvider = "getData")
	public void CreateContactTest(String FirstName , String LastName) {
		
		System.out.println("Firstname :"+ FirstName + "Lastname :"+ LastName);
	}
	
	@DataProvider
	public Object[][] getData(){
		Object[][] objArr = new Object[3][2];
		objArr[0][0] = "Deepak";
		objArr[0][1] = "HR";
		
		objArr[1][0] = "Sam";
		objArr[1][1] = "SH";
		
		objArr[2][0] = "Jhon";
		objArr[2][1] = "SMITH";
		
		
		return objArr;
		
		
	}
}
