package TestNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderCreateContact_DP_Test1 {

	@Test(dataProvider = "getData")
	public void CreateContactTest(String FirstName , String LastName , String PhoneNumber) {
		
		System.out.println("Firstname :"+ FirstName + "Lastname :"+ LastName + "Phonenumber :"+ PhoneNumber);
	}
	
	@DataProvider
	public Object[][] getData(){
		Object[][] objArr = new Object[3][3];
		objArr[0][0] = "Deepak";
		objArr[0][1] = "HR";
		objArr[0][2] = "1234567890";
		
		objArr[1][0] = "Sam";
		objArr[1][1] = "SH";
		objArr[1][2] = "1234567891";
		
		objArr[2][0] = "Jhon";
		objArr[2][1] = "SMITH";
		objArr[2][2] = "1234567892";
		
		
		return objArr;
		
		
	}
}
