package com.qaproject.tests;

import com.aventstack.extentreports.Status;
import com.qaproject.utils.ConfigReader;
import com.qaproject.utils.DriverFactory;
import com.qaproject.utils.ExtentReportManager;
import com.qaproject.utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

/**
 * Base test class — handles driver lifecycle and ExtentReports wiring.
 * All test classes extend this.
 */
public class BaseTest {

    protected WebDriver driver;

    @BeforeSuite
    public void initReport() {
        ExtentReportManager.getInstance();
    }

    @BeforeMethod
    public void setUp(Method method) {
        driver = DriverFactory.getDriver();
        ExtentReportManager.setTest(
            ExtentReportManager.getInstance().createTest(method.getName())
        );
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            if (ConfigReader.screenshotOnFailure()) {
                String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getName());
                ExtentReportManager.getTest()
                    .addScreenCaptureFromPath(screenshotPath, "Failure Screenshot");
            }
            ExtentReportManager.getTest().log(Status.FAIL, result.getThrowable());
        } else if (result.getStatus() == ITestResult.SKIP) {
            ExtentReportManager.getTest().log(Status.SKIP, "Test skipped");
        } else {
            ExtentReportManager.getTest().log(Status.PASS, "Test passed");
        }
        DriverFactory.quitDriver();
    }

    @AfterSuite
    public void flushReport() {
        ExtentReportManager.getInstance().flush();
    }
}
