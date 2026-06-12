package util;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.example.base.BaseTest;

public class ExtentManager extends BaseTest {
    private static ExtentReports extent;

    public static ExtentReports getInstance(){
        ExtentSparkReporter reporter = new ExtentSparkReporter("test-output/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(reporter);


        return extent;
    }

}
