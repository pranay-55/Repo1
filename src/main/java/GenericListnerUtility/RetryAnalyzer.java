package GenericListnerUtility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer
{

	@Override
	public boolean retry(ITestResult result) {
		
		int count =0;
		int fcount = 3;
		while(count<fcount)
		{
			count++;
			return true;
			
		}
		
		return false;
	}

}
