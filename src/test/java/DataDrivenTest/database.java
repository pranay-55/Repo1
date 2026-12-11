package DataDrivenTest;

import java.sql.Connection;
import java.sql.DriverManager;

import com.mysql.jdbc.Driver;

public class database {

	public static void main(String[] args) throws Throwable 
	{
	
		//Step 1 : load / register the data driver
		Driver driverRef = new Driver();  
		DriverManager.registerDriver(driverRef);
		
		//Step 2 : connect to database
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/projects", "root", "root");
		System.out.println("===Done===");
		//Step 3 : create Sql statement
		//Step 4 : execute select query & get result
		//Step 5 : close the connection

	}

}
