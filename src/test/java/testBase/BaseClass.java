package testBase;                                                       // Base package containing core framework classes (setup, teardown, utilities)

import java.io.File;                                                    // Used to represent files/directories (screenshots)
import java.io.FileReader;                                              // Reads configuration files
import java.io.IOException;                                             // Handles IO-related exceptions
import java.net.URI;
import java.net.URISyntaxException;
import java.text.SimpleDateFormat;                                      // Formats date for timestamps
import java.time.Duration;                                              // Defines wait durations
import java.util.Date;                                                  // Gets current date/time
import java.util.Properties;                                            // Loads key-value pairs from config file

import org.apache.commons.lang3.RandomStringUtils;                      // Generates random strings/numbers
import org.openqa.selenium.OutputType;                                  // Screenshot output type
import org.openqa.selenium.Platform;                                    // OS type for remote execution
import org.openqa.selenium.TakesScreenshot;                             // Interface for screenshot capture
import org.openqa.selenium.WebDriver;                                   // Main Selenium WebDriver interface
import org.openqa.selenium.chrome.ChromeDriver;                         // Chrome browser driver
import org.openqa.selenium.edge.EdgeDriver;                             // Edge browser driver
import org.openqa.selenium.firefox.FirefoxDriver;                       // Firefox browser driver
import org.openqa.selenium.remote.DesiredCapabilities;                 // Defines browser & OS for Grid
import org.openqa.selenium.remote.RemoteWebDriver;                     // Connects tests to Selenium Grid

import org.testng.annotations.AfterClass;                               // Runs after all tests in class
import org.testng.annotations.BeforeClass;                              // Runs before all tests in class
import org.testng.annotations.Parameters;                               // Reads parameters from testng.xml

import org.apache.logging.log4j.LogManager;                             // Creates Log4j logger
import org.apache.logging.log4j.Logger;                                 // Used to log execution details

public class BaseClass {                                                // Parent class inherited by all test classes

    public static WebDriver driver;                                     // Shared WebDriver instance
    public Logger logger;                                                // Logger for logging test execution
    public Properties p;                                                 // Stores config.properties values

    @BeforeClass(groups = {"Sanity","Regression","Master"})              // Executes before tests (group-wise)
    @Parameters({"os","browser"})                                        // Receives OS and browser from testng.xml
    public void setup(String os, String br) throws IOException, URISyntaxException {         // Setup method initializes browser & config

        FileReader file = new FileReader("./src//test//resources//config.properties"); // Load config file
        p = new Properties();                                            // Create Properties object
        p.load(file);                                                    // Read config values into Properties

        logger = LogManager.getLogger(this.getClass());                  // Initialize logger for this class

        if (p.getProperty("execution_env").equalsIgnoreCase("remote")) { // Check if execution is remote

            DesiredCapabilities capabilities = new DesiredCapabilities();// Create Grid capabilities

            if (os.equalsIgnoreCase("windows")) {                        // If OS is Windows
                capabilities.setPlatform(Platform.WINDOWS);
            } else if (os.equalsIgnoreCase("linux")) {                   // If OS is Linux
                capabilities.setPlatform(Platform.LINUX);
            } else if (os.equalsIgnoreCase("mac")) {                     // If OS is Mac
                capabilities.setPlatform(Platform.MAC);
            } else {
                System.out.println("No matching OS");                    // Invalid OS input
                return;                                                  // Stop execution
            }

            switch (br.toLowerCase()) {                                  // Select browser for Grid
                case "chrome": capabilities.setBrowserName("chrome"); break;
                case "edge": capabilities.setBrowserName("MicrosoftEdge"); break;
                case "firefox": capabilities.setBrowserName("firefox"); break;
                default: System.out.println("No matching browser"); return;
            }

         //   driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), capabilities);   //Deprecated way to initialize remote WebDriver
            
            driver = new RemoteWebDriver(new URI("http://localhost:4444/wd/hub").toURL(),capabilities); //Initialize remote WebDriver
        }

        if (p.getProperty("execution_env").equalsIgnoreCase("local")) {  // Check if execution is local

            switch (br.toLowerCase()) {                                  // Select local browser
                case "chrome": 
                	driver = new ChromeDriver(); 
                	break;
                case "edge": 
                	driver = new EdgeDriver(); 
                	break;
                case "firefox": 
                	driver = new FirefoxDriver(); 
                	break;
                default: 
                	System.out.println("Invalid browser name"); 
                	return;
            }
        }

        driver.manage().deleteAllCookies();                              // Clear cookies for clean session
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // Apply implicit wait
        driver.get(p.getProperty("appURL"));                             // Navigate to application URL
        driver.manage().window().maximize();                             // Maximize browser window
    }

    @AfterClass(groups = {"Sanity","Regression","Master"})               // Executes after all tests
    public void tearDown() {
        driver.quit();                                                   // Close browser and end session
    }

    public String randomeString() {                                      // Generates random alphabetic string
        return RandomStringUtils.randomAlphabetic(5);
    }

    public String randomeNumber() {                                      // Generates random numeric string
        return RandomStringUtils.randomNumeric(10);
    }

    public String randomeAlphaNumberic() {                               // Generates random alphanumeric string
        String generatedString = RandomStringUtils.randomAlphabetic(3); // Random letters
        String generatedNumber = RandomStringUtils.randomNumeric(3);    // Random numbers
        return generatedString + "@" + generatedNumber;                 // Combine both
    }

    public String captureScreen(String tname) throws IOException {      // Captures screenshot on failure

        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss")        // Generate timestamp
                .format(new Date());

        TakesScreenshot ts = (TakesScreenshot) driver;                  // Convert driver to screenshot interface
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);          // Capture screenshot

        String targetFilePath = System.getProperty("user.dir")           // Build screenshot path
                + "\\screenshots\\" + tname + "_" + timeStamp + ".png";

        File targetFile = new File(targetFilePath);                     // Create destination file
        sourceFile.renameTo(targetFile);                                 // Save screenshot

        return targetFilePath;                                           // Return screenshot path
    }
}
