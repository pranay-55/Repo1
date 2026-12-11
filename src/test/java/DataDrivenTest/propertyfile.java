package DataDrivenTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class propertyfile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		//step 1: Get the Java Representation Object Of The Physical File
		FileInputStream fis = new FileInputStream("C:\\Users\\Parag\\OneDrive\\Desktop\\TekPyramid\\vtiger.properties");
		
		//step 2: using Properties class, load all the keys
		Properties pObj = new Properties();
		pObj.load(fis);
		
		//step 3: get the value based on key
		System.out.println(pObj.getProperty("Browser"));

	}

}
