package com.techneya.utils;

import com.techneya.config.ConfigFactory;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;


public class RetryAnalyzer implements IRetryAnalyzer {
    
    private int count = 0;
    private int maxRetryCount = ConfigFactory.getConfig().retryCount();
    
    @Override
    public boolean retry(ITestResult result) {
        if (count < maxRetryCount) {
            count++;
            return true;
        }
        return false;
    }
}

