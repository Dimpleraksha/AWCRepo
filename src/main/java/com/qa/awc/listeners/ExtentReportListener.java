package com.qa.awc.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.*;

import com.qa.awc.factory.PlaywrightFactory;
import com.qa.awc.utility.ExtentManager;
import com.qa.awc.utility.ScreenshotUtil;
import com.aventstack.extentreports.MediaEntityBuilder;

public class ExtentReportListener implements ITestListener {

    private static ExtentReports extent = ExtentManager.getExtentReport();

    private static ThreadLocal<ExtentTest> extentTest =
            new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {

        System.out.println("Execution Started");
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest test = extent.createTest(result.getMethod().getMethodName());

        extentTest.set(test);

        // Assign Category (Tags)
        test.assignCategory(result.getTestClass().getRealClass().getSimpleName());

        // Assign Author
        test.assignAuthor("Dimple");

        // Assign Device / Browser
        test.assignDevice("Chrome");

        test.info("Test Started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        extentTest.get().pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        extentTest.get().fail(result.getThrowable());

        String screenshot = ScreenshotUtil.captureScreenshot(
                PlaywrightFactory.getPage(),
                result.getMethod().getMethodName());
        System.out.println("Screenshot saved at: " + screenshot);

        try {

        	extentTest.get().fail("Screenshot",
        	        MediaEntityBuilder.createScreenCaptureFromPath(screenshot).build());

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        extentTest.get().skip(result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();

        System.out.println("Execution Finished");
    }
}