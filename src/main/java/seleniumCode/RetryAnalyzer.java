package main.java.seleniumCode;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    int retry_count = 0;
    int max_count = 2;

    @Override
    public boolean retry(ITestResult result) {
        if(retry_count<max_count){
            retry_count++;
            return true;
        }
        return false;
    }
}
