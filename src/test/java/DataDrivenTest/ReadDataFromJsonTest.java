package DataDrivenTest;

import java.io.IOException;
import java.text.ParseException;
import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class ReadDataFromJsonTest {

	public static void main(String[] args) throws Throwable,IOException,ParseException
	{
		
		//Step 1: parse JSon Physical file in to Java Obeject using JSonParse class
		JSONParser parser = new JSONParser();
		Object obj = parser.parse(new FileReader("C:\\Users\\Parag\\OneDrive\\Desktop\\TekPyramid\\appCommonData.json"));
		
       //Step 2: Convert java Object in to JSonObject using down casting
		JSONObject map =(JSONObject)obj;
		
       //Step 3: Get the value from json file using key	
		System.out.println(map.get("url"));
		System.out.println(map.get("browser"));
		System.out.println(map.get("username"));
		System.out.println(map.get("password"));
		System.out.println(map.get("timeOut"));
	}

}
