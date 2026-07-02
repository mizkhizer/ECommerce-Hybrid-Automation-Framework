package utilities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class ExtentManager 
{

    private static ExtentReports extent;

    public static ExtentReports getInstance() 
    {

        if(extent == null) 
        {

            String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            String reportPath = "reports/AutomationReport_" + timeStamp + ".html";

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

            spark.config().setReportName("E-Commerce Hybrid Automation Report");

            spark.config().setDocumentTitle("Automation Execution Report");

            extent = new ExtentReports();

            extent.attachReporter(spark);

            extent.setSystemInfo("Framework", "Hybrid Framework");

            extent.setSystemInfo("Automation", "Selenium + Rest Assured");

            extent.setSystemInfo("Build Tool", "Maven");

            extent.setSystemInfo("Executed By", "Mizan Khizer");
        }

        return extent;
        
        
        
    }
    
    
    
}








