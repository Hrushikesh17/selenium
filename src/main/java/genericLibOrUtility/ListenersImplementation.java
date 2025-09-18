package genericLibOrUtility;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListenersImplementation implements ITestListener {

	public void onTestStart(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		Reporter.log(methodName + " starts");
	}

	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		Reporter.log(methodName + " pass");
	}

	public void onTestFailure(ITestResult result) {
		SeleniumUtility SUTIL = new SeleniumUtility();
		String methodName = result.getMethod().getMethodName();
		try {
			SUTIL.captureScreenshot(BaseClass.driver, methodName);

			Reporter.log(methodName + " fails");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void onTestSkipped(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		Reporter.log(methodName + " skips");
	}

}
