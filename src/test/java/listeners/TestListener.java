package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import utilities.ExtentManager;
import utilities.LoggerUtility;


public class TestListener implements ITestListener 
{

	private static ExtentReports extent = ExtentManager.getInstance();

    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	
	
	
    @Override
    public void onStart(ITestContext context) 
    {
        LoggerUtility.logger.info("Execution Started");
    }
    
    
    
    
    
    @Override
    public void onTestStart(ITestResult result) 
    {

    	test.set(extent.createTest(result.getMethod().getMethodName()));
    	LoggerUtility.logger.info(result.getName() + " Started");
    }

    
    
    
    
    
    @Override
    public void onTestSuccess(ITestResult result) 
    {

    	test.get().pass("Test Passed");
    	LoggerUtility.logger.info(result.getName() + " Passed");

    }
    
    
    
    
    
    
    @Override
    public void onTestFailure(ITestResult result) 
    {

    	test.get().fail(result.getThrowable());
    	LoggerUtility.logger.error(result.getName() + " Failed");
    	
    }

    
    
    
    
    
    @Override
    public void onTestSkipped(ITestResult result) 
    {

    	test.get().skip("Test Skipped");
    	LoggerUtility.logger.warn(result.getName() + " Skipped");

    }
    
    
    	
    
    
    @Override
    public void onFinish(ITestContext context) 
    {
    	
        extent.flush();
        LoggerUtility.logger.info("Execution Finished");
        
    }
    

    
    
    
}




