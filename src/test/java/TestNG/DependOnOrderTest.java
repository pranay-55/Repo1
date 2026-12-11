package TestNG;

import org.testng.annotations.Test;

public class DependOnOrderTest {
	@Test
	public void CreateOrderTest() {
		System.out.println("Execute CreateOrderTest==>123");
	}
	
	@Test(dependsOnMethods = "CreateOrderTest")
	public void BillingAnOrderTest() {
		System.out.println("Execute BillingAnOrderTest==>123");
	}
	
}
