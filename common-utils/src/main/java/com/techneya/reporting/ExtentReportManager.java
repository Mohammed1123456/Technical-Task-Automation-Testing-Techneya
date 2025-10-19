package com.techneya.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;


public class ExtentReportManager {
    
    private static ExtentReports extentReports;
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
    
    private ExtentReportManager() {
    }
    
    public static ExtentReports createInstance(String reportName, String documentTitle) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        String fileName = reportName + "_" + timestamp + ".html";
        String reportPath = System.getProperty("user.dir") + "/test-reports/" + fileName;
        
        // Create directory if it doesn't exist
        new File(System.getProperty("user.dir") + "/test-reports/").mkdirs();
        
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
        sparkReporter.config().setTheme(Theme.STANDARD);
        sparkReporter.config().setDocumentTitle(documentTitle);
        sparkReporter.config().setReportName(reportName);
        sparkReporter.config().setEncoding("utf-8");
        sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");
        
        extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);
        extentReports.setSystemInfo("Operating System", System.getProperty("os.name"));
        extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
        extentReports.setSystemInfo("User", System.getProperty("user.name"));
        
        return extentReports;
    }
    
    public static synchronized ExtentReports getInstance() {
        if (Objects.isNull(extentReports)) {
            createInstance("TestReport", "Automation Test Results");
        }
        return extentReports;
    }
    
    public static synchronized ExtentTest getTest() {
        return extentTest.get();
    }
    
    public static synchronized void setTest(ExtentTest test) {
        extentTest.set(test);
    }
    
    public static synchronized void unload() {
        extentTest.remove();
    }
}

