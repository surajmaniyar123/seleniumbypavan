package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseClass_Options {

    public static WebDriver driver;
    public Logger logger;
    public Properties p;

    @BeforeClass(groups = {"Sanity","Regression","Master"})
    @Parameters({"os","browser"})
    public void setup(String os, String br) throws IOException, URISyntaxException {

        FileReader file = new FileReader("./src//test//resources//config.properties");
        p = new Properties();
        p.load(file);

        logger = LogManager.getLogger(this.getClass());

        // ================= REMOTE EXECUTION =================
        if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {

            switch (br.toLowerCase()) {

                case "chrome":
                    ChromeOptions chromeOptions = new ChromeOptions();

                    if (os.equalsIgnoreCase("windows"))
                        chromeOptions.setPlatformName("WINDOWS");
                    else if (os.equalsIgnoreCase("linux"))
                        chromeOptions.setPlatformName("LINUX");
                    else if (os.equalsIgnoreCase("mac"))
                        chromeOptions.setPlatformName("MAC");
                    else {
                        System.out.println("No matching OS");
                        return;
                    }

                    driver = new RemoteWebDriver(
                            new URI("http://localhost:4444/wd/hub").toURL(),
                            chromeOptions
                    );
                    break;

                case "edge":
                    EdgeOptions edgeOptions = new EdgeOptions();

                    if (os.equalsIgnoreCase("windows"))
                        edgeOptions.setPlatformName("WINDOWS");
                    else if (os.equalsIgnoreCase("linux"))
                        edgeOptions.setPlatformName("LINUX");
                    else if (os.equalsIgnoreCase("mac"))
                        edgeOptions.setPlatformName("MAC");
                    else {
                        System.out.println("No matching OS");
                        return;
                    }

                    driver = new RemoteWebDriver(
                            new URI("http://localhost:4444/wd/hub").toURL(),
                            edgeOptions
                    );
                    break;

                case "firefox":
                    FirefoxOptions firefoxOptions = new FirefoxOptions();

                    if (os.equalsIgnoreCase("windows"))
                        firefoxOptions.setPlatformName("WINDOWS");
                    else if (os.equalsIgnoreCase("linux"))
                        firefoxOptions.setPlatformName("LINUX");
                    else if (os.equalsIgnoreCase("mac"))
                        firefoxOptions.setPlatformName("MAC");
                    else {
                        System.out.println("No matching OS");
                        return;
                    }

                    driver = new RemoteWebDriver(
                            new URI("http://localhost:4444/wd/hub").toURL(),
                            firefoxOptions
                    );
                    break;

                default:
                    System.out.println("No matching browser");
                    return;
            }
        }

        // ================= LOCAL EXECUTION =================
        if (p.getProperty("execution_env").equalsIgnoreCase("local")) {

            switch (br.toLowerCase()) {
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

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(p.getProperty("appURL"));
        driver.manage().window().maximize();
    }

    @AfterClass(groups = {"Sanity","Regression","Master"})
    public void tearDown() {
        driver.quit();
    }

    // ================= UTIL METHODS =================

    public String randomeString() {
        return RandomStringUtils.randomAlphabetic(5);
    }

    public String randomeNumber() {
        return RandomStringUtils.randomNumeric(10);
    }

    public String randomeAlphaNumberic() {
        String generatedString = RandomStringUtils.randomAlphabetic(3);
        String generatedNumber = RandomStringUtils.randomNumeric(3);
        return generatedString + "@" + generatedNumber;
    }

    public String captureScreen(String tname) throws IOException {

        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss")
                .format(new Date());

        TakesScreenshot ts = (TakesScreenshot) driver;
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);

        String targetFilePath = System.getProperty("user.dir")
                + "\\screenshots\\" + tname + "_" + timeStamp + ".png";

        File targetFile = new File(targetFilePath);
        sourceFile.renameTo(targetFile);

        return targetFilePath;
    }
}
