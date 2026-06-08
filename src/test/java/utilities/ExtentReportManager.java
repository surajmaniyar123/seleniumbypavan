package utilities;                                                      // This package contains utility/helper classes that provide common reusable functionality across the automation framework.

import java.awt.Desktop;                                                // Desktop class is used to open files (like HTML reports) in the system's default browser automatically.
import java.io.File;                                                    // File class represents a file or directory path in the system.
import java.io.IOException;                                             // IOException handles input/output related exceptions such as file not found, unable to open file, etc.

import java.text.SimpleDateFormat;                                      // Used to format date and time into a readable pattern.
import java.util.Date;                                                  // Date class provides current system date and time.
import java.util.List;                                                  // List interface is used to store multiple values (TestNG groups).

/* ===================== EMAIL RELATED IMPORTS ===================== */

import javax.mail.Authenticator;                                        // Authenticator is used to authenticate the email sender.
import javax.mail.Message;                                              // Message represents the email message structure.
import javax.mail.Multipart;                                            // Multipart allows sending email with multiple parts (text + attachment).
import javax.mail.PasswordAuthentication;                               // Used to pass sender email & password securely.
import javax.mail.Session;                                              // Session establishes a mail session with SMTP server.
import javax.mail.Transport;                                            // Transport is responsible for sending the email.
import javax.mail.internet.InternetAddress;                             // Represents email addresses (From / To).
import javax.mail.internet.MimeBodyPart;                                // Each body part of an email (text or attachment).
import javax.mail.internet.MimeMessage;                                 // MIME message supports attachments and rich content.
import javax.mail.internet.MimeMultipart;                               // MIME multipart holds multiple body parts together.

import java.util.Properties;                                            // Properties class stores SMTP server configurations.

/* ===================== TESTNG IMPORTS ===================== */

import org.testng.ITestContext;                                         // Provides information about the current test execution context.
import org.testng.ITestListener;                                        // Listener interface to listen to test execution events.
import org.testng.ITestResult;                                          // Stores result of individual test case execution.

/* ===================== EXTENT REPORT IMPORTS ===================== */

import com.aventstack.extentreports.ExtentReports;                      // Main Extent report engine.
import com.aventstack.extentreports.ExtentTest;                         // Represents individual test entries in the report.
import com.aventstack.extentreports.Status;                             // Enum for test status (PASS, FAIL, SKIP).
import com.aventstack.extentreports.reporter.ExtentSparkReporter;       // Generates HTML reports using Spark reporter.
import com.aventstack.extentreports.reporter.configuration.Theme;       // Used to set report theme (DARK / STANDARD).

import testBase.BaseClass;                                              // BaseClass contains reusable methods like screenshot capture.

/* ================================================================= */

public class ExtentReportManager implements ITestListener {             // This class listens to TestNG execution events and generates Extent HTML reports automatically.

	public ExtentSparkReporter sparkReporter;                            // Responsible for report UI & formatting.
	public ExtentReports extent;                                         // Main Extent report object that manages test logs.
	public ExtentTest test;                                              // Used to log steps for individual test cases.
	String repName;                                                      // Stores the dynamically generated report name.

	/* ===================== ON START ===================== */

	@Override
	public void onStart(ITestContext testContext) {                      // This method executes BEFORE the test suite starts.

		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss")     // Generate a timestamp to create a unique report name
				.format(new Date());

		repName = "Test-Report-" + timeStamp + ".html";                   // Create report file name using timestamp
		sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName);// Set report file location inside "reports" folder

		sparkReporter.config().setDocumentTitle("opencart Automation Report"); // Configure report title
		sparkReporter.config().setReportName("opencart Functional Testing");  // Configure report name
		sparkReporter.config().setTheme(Theme.DARK);                          // Configure report theme

		extent = new ExtentReports();                                     // Initialize ExtentReports object
		extent.attachReporter(sparkReporter);                              // Attach Spark reporter to ExtentReports

		extent.setSystemInfo("Application", "opencart");                  // Add application info
		extent.setSystemInfo("Module", "Admin");                          // Add module info
		extent.setSystemInfo("Sub Module", "Customers");                  // Add sub-module info
		extent.setSystemInfo("User Name", System.getProperty("user.name"));// Add user name
		extent.setSystemInfo("Environment", "QA");                        // Add environment info

		String os = testContext.getCurrentXmlTest().getParameter("os");   // Fetch OS value from testng.xml
		extent.setSystemInfo("Operating System", os);                     // Add OS info to report

		String browser = testContext.getCurrentXmlTest().getParameter("browser"); // Fetch browser value from testng.xml
		extent.setSystemInfo("Browser", browser);                         // Add browser info to report

		List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups(); // Fetch TestNG groups

		if (!includedGroups.isEmpty()) {                                  // Check if groups are defined
			extent.setSystemInfo("Groups", includedGroups.toString());    // Add groups info
		}
	}

	/* ===================== ON TEST SUCCESS ===================== */

	@Override
	public void onTestSuccess(ITestResult result) {                      // Called when a test case PASSES

		test = extent.createTest(result.getTestClass().getName());        // Create a test entry in the report
		test.assignCategory(result.getMethod().getGroups());              // Assign TestNG groups as categories
		test.log(Status.PASS, result.getName() + " got successfully executed"); // Log PASS status
	}

	/* ===================== ON TEST FAILURE ===================== */

	@Override
	public void onTestFailure(ITestResult result) {                      // Called when a test case FAILS

		test = extent.createTest(result.getTestClass().getName());        // Create test entry
		test.assignCategory(result.getMethod().getGroups());              // Assign categories

		test.log(Status.FAIL, result.getName() + " got failed");          // Log failure status
		test.log(Status.INFO, result.getThrowable().getMessage());        // Log exception/error message

		try {
			String screenshotPath = new BaseClass().captureScreen(result.getName()); // Capture screenshot using BaseClass
			test.addScreenCaptureFromPath(screenshotPath);               // Attach screenshot to report
		} catch (IOException e) {
			e.printStackTrace();                                          // Handle IO exception
		}
	}

	/* ===================== ON TEST SKIPPED ===================== */

	@Override
	public void onTestSkipped(ITestResult result) {                      // Called when a test case is SKIPPED

		test = extent.createTest(result.getTestClass().getName());        // Create test entry
		test.assignCategory(result.getMethod().getGroups());              // Assign category

		test.log(Status.SKIP, result.getName() + " got skipped");         // Log skipped status
		test.log(Status.INFO, result.getThrowable().getMessage());        // Log skip reason
	}

	/* ===================== ON FINISH ===================== */

	@Override
	public void onFinish(ITestContext testContext) {                     // Called AFTER the entire test suite execution

		extent.flush();                                                   // Write all logs into the report file

		String pathOfExtentReport = System.getProperty("user.dir")        // Get full path of the generated report
				+ "\\reports\\" + repName;

		File extentReport = new File(pathOfExtentReport);                 // Create File object for report

		try {
			Desktop.getDesktop().browse(extentReport.toURI());            // Automatically open report in default browser
		} catch (IOException e) {
			e.printStackTrace();                                          // Handle exception
		}
	}

	/* ===================== SEND EMAIL METHOD ===================== */

	public void sendEmail(String senderEmail, String senderPassword, String recipientEmail) {

		Properties properties = new Properties();                         // Configure SMTP server properties
		properties.put("mail.smtp.auth", "true");                         // Enable authentication
		properties.put("mail.smtp.starttls.enable", "true");              // Enable TLS
		properties.put("mail.smtp.host", "smtp.gmail.com");               // Gmail SMTP host
		properties.put("mail.smtp.port", "587");                          // Gmail SMTP port

		Session session = Session.getInstance(properties, new Authenticator() { // Create email session with authentication
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(senderEmail, senderPassword); // Authenticate sender
			}
		});

		try {
			Message message = new MimeMessage(session);                   // Create email message
			message.setFrom(new InternetAddress(senderEmail));            // Set sender email
			message.setRecipient(Message.RecipientType.TO, new InternetAddress(recipientEmail)); // Set recipient
			message.setSubject("Test Report with attachment");            // Set email subject

			Multipart multipart = new MimeMultipart();                    // Create multipart email

			MimeBodyPart attachmentPart = new MimeBodyPart();             // Create attachment body part
			attachmentPart.attachFile(".\\reports\\" + repName);          // Attach report file
			attachmentPart.setFileName(repName);                          // Set attachment name

			MimeBodyPart textPart = new MimeBodyPart();                   // Create text body part
			textPart.setText("Please find the attached test execution report."); // Email body text

			multipart.addBodyPart(textPart);                              // Add text part
			multipart.addBodyPart(attachmentPart);                        // Add attachment part

			message.setContent(multipart);                                // Set multipart content
			Transport.send(message);                                      // Send email

			System.out.println("Email sent successfully!");               // Confirmation message

		} catch (Exception e) {
			e.printStackTrace();                                          // Handle exception
		}
	}
}
