package utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import testBase.ThreadSafeBaseClass; // Updated base class

import java.io.IOException;
import java.util.List;

public class ThreadSafeListner implements ITestListener {

    ExtentManager reportManager = new ExtentManager();

    @Override
    public void onStart(ITestContext testContext) {
        String os = testContext.getCurrentXmlTest().getParameter("os");
        String browser = testContext.getCurrentXmlTest().getParameter("browser");
        List<String> groups = testContext.getCurrentXmlTest().getIncludedGroups();
        reportManager.initReport(os, browser, groups);
    }

    @Override
    public void onTestStart(ITestResult result) {
        reportManager.createTest(result.getTestClass().getName(), result.getMethod().getGroups());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        reportManager.logPass(result.getName() + " got successfully executed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String screenshotPath = null;
        try {
            // ✅ Use the thread-safe driver from ThreadSafeBaseClass
            screenshotPath = new ThreadSafeBaseClass().captureScreen(result.getName());
            // OR if captureScreen is made static:
            // screenshotPath = ThreadSafeBaseClass.captureScreen(result.getName());
        } catch (IOException e) {
            e.printStackTrace();
        }

        reportManager.logFail(result.getName() + " got failed", result.getThrowable(), screenshotPath);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        reportManager.logSkip(result.getName() + " got skipped", result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext testContext) {
        reportManager.flushReport();
    }
}