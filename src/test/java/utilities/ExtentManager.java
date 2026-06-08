package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    private String repName;

    // ===================== INIT REPORT =====================
    public void initReport(String os, String browser, List<String> groups) {

        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        repName = "Test-Report-" + timeStamp + ".html";

        sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName);
        sparkReporter.config().setDocumentTitle("opencart Automation Report");
        sparkReporter.config().setReportName("opencart Functional Testing");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Application", "opencart");
        extent.setSystemInfo("Module", "Admin");
        extent.setSystemInfo("Sub Module", "Customers");
        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("Operating System", os);
        extent.setSystemInfo("Browser", browser);

        if (groups != null && !groups.isEmpty()) {
            extent.setSystemInfo("Groups", groups.toString());
        }
    }

    // ===================== CREATE TEST =====================
    public void createTest(String testName, String[] groups) {
        test.set(extent.createTest(testName));
        test.get().assignCategory(groups);
    }

    // ===================== LOG STATUS =====================
    public void logPass(String message) {
        test.get().log(Status.PASS, message);
    }

    public void logFail(String message, Throwable throwable, String screenshotPath) {
        test.get().log(Status.FAIL, message);
        test.get().log(Status.INFO, throwable.getMessage());
        if (screenshotPath != null) {
		    test.get().addScreenCaptureFromPath(screenshotPath);
		}
    }

    public void logSkip(String message, Throwable throwable) {
        test.get().log(Status.SKIP, message);
        test.get().log(Status.INFO, throwable.getMessage());
    }

    // ===================== FLUSH REPORT =====================
    public void flushReport() {
        extent.flush();
        String pathOfExtentReport = System.getProperty("user.dir") + "\\reports\\" + repName;
        File extentReport = new File(pathOfExtentReport);
        try {
            Desktop.getDesktop().browse(extentReport.toURI());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ===================== GETTER FOR THREADLOCAL TEST =====================
    public ThreadLocal<ExtentTest> getTest() {
        return test;
    }

    // ===================== GET REPORT NAME =====================
    public String getReportName() {
        return repName;
    }
}
