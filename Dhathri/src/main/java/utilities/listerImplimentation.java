package utilities;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class listerImplimentation implements ITestListener {

	public void onTestFailure(ITestResult result) {
	ThreadUsage.getDriver().close();	
	}

	public void onTestSkipped(ITestResult result) {
		ThreadUsage.getDriver().close();
	}
	
	

}
