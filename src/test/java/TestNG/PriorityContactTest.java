package TestNG;

import org.testng.annotations.Test;

public class PriorityContactTest {
	@Test(priority = 1)
	public void CreateContactTest() {
		System.out.println("Execute CreateContact");
	}
	
	@Test(priority = 3)
	public void ModifyContactTest() {
		System.out.println("Execute ModifyCreateContact");
	}

	@Test(priority = 2)
	public void DeleteCreateContactTest() {
		System.out.println("Execute DeleteCreateContact");
	}


// Best Approch


	@Test(priority = 1)
	public void CreateContactTest1() {
		System.out.println("Execute CreateContact With -->HDFC ");
	}
	
	@Test(priority = 3)
	public void ModifyContactTest2() {
		System.out.println("Execute Query Insert Contact in DB");
		System.out.println("Execute ModifyCreateContact -->ICICI_1");
	}

	@Test(priority = 2)
	public void DeleteCreateContactTest3() {
		System.out.println("Execute Query Insert Contact in DB--> UPI");
		System.out.println("Execute DeleteCreateContact UPI");
	}
}

