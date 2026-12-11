package TestNG;

import org.testng.annotations.Test;

public class ContactTest {

	@Test
	public void test1() {
		System.out.println("Execute Test");
	}

	@Test
	public void CreateConntact() {
		System.out.println("Execute CreateContact");
	}
	
	@Test
	public void CreateContactWithMobileNumberTest() {
		System.out.println("Execute CreateContactWithNumber");
	}
}
