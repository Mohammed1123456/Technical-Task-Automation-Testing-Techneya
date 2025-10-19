package com.techneya.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import org.testng.*;

import java.util.Arrays;


public class ExtentTestListener implements ITestListener, ISuiteListener {
    
    private static ExtentReports extentReports;
    
    @Override
    public void onStart(ISuite suite) {
        extentReports = ExtentReportManager.createInstance(
            suite.getName(),
            "Automation Test Execution Report"
        );
    }
    
    @Override
    public void onFinish(ISuite suite) {
        if (extentReports != null) {
            extentReports.flush();
        }
    }
    
    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        
        ExtentTest test = extentReports.createTest(testName, description);
        test.assignCategory(result.getTestClass().getName());
        
        String[] groups = result.getMethod().getGroups();
        if (groups.length > 0) {
            test.assignCategory(groups);
        }
        
        ExtentReportManager.setTest(test);
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = ExtentReportManager.getTest();
        test.log(Status.PASS, MarkupHelper.createLabel(
            result.getMethod().getMethodName() + " - PASSED", 
            ExtentColor.GREEN
        ));
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ExtentReportManager.getTest();
        test.log(Status.FAIL, MarkupHelper.createLabel(
            result.getMethod().getMethodName() + " - FAILED", 
            ExtentColor.RED
        ));
        test.fail(result.getThrowable());
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = ExtentReportManager.getTest();
        test.log(Status.SKIP, MarkupHelper.createLabel(
            result.getMethod().getMethodName() + " - SKIPPED", 
            ExtentColor.YELLOW
        ));
        test.skip(result.getThrowable());
    }
}

