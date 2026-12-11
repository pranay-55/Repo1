package TestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class config_annotation {
	
	@BeforeSuite
	public void configBS() {
	    System.out.println("Execute BS");		
	}
	
	@AfterSuite
	public void configAS() {
	    System.out.println("Execute AS");	
		
	}
	
	
	@BeforeClass
	public void configBC() {
	    System.out.println("Execute BC");	
		
	}
	
	@BeforeMethod
	public void configBM() {
	    System.out.println("Execute BM");
	}


	@Test
	public void createContact() {
		System.out.println("Execute createContact");
	}
	
	@Test
	public void createContactWithDate() {
		System.out.println("Execute createContactWithDate");
	}
	
	@AfterMethod
	public void configAM() {
		System.out.println("Execute AM");
	}
		
	@AfterClass
	public void configAC() {
		System.out.println("Execute AC");
		
	}

}
