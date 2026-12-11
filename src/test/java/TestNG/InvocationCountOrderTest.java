package TestNG;

import org.testng.annotations.Test;

public class InvocationCountOrderTest {
	
  @Test(invocationCount = 10)
public void CreateOrderTest() {
	System.out.println("Execute CreateOrderTest==>123");
}

  @Test(enabled = false)
public void BillingAnOrderTest() {
	System.out.println("Execute BillingAnOrderTest==>123");
}
}
