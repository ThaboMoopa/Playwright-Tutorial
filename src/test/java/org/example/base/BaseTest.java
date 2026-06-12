package org.example.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import util.ExtentManager;

import java.lang.reflect.Method;
import java.nio.file.Paths;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;
    protected ExtentReports reports;
    protected ExtentTest tests;

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method)
    {
        reports = ExtentManager.getInstance();
        tests = reports.createTest(method.getName());
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setExecutablePath(Paths.get("/Applications/Google Chrome.app/Contents/MacOS/Google Chrome")));
        page = browser.newPage();
        reports = new ExtentReports();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result){

        if(result.getStatus() == ITestResult.FAILURE)
            tests.fail(result.getThrowable());
        else if(result.getStatus() == ITestResult.SUCCESS)
            tests.pass("Test passed");
        else
            tests.skip("Test skipped");
        reports.getReport();
        reports.flush();


        if(browser != null)browser.close();
        if(playwright != null) playwright.close();

    }
}
