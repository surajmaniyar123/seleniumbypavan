package utilities;

import java.util.List;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import testBase.BaseClass;

public class TestListener implements ITestListener {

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
            screenshotPath = new BaseClass().captureScreen(result.getName());
        } catch (Exception e) {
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
