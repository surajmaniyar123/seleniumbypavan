package testCases;                                                    // Package for storing all test case classes

import org.testng.Assert;                                             // TestNG assertion class for validations
import org.testng.annotations.Test;                                    // TestNG annotation for test methods

import pageObjects.HomePage;                                           // Import HomePage POM class
import pageObjects.LoginPage;                                          // Import LoginPage POM class
import pageObjects.MyAccountPage;                                      // Import MyAccountPage POM class
import testBase.BaseClass;                                             // Import BaseClass for common setup, teardown, and driver

public class TC002_LoginTest extends BaseClass {                       // Test case class for login functionality, extends BaseClass

    @Test(groups={"Sanity","Master"})                                   // TestNG annotation marking this as part of Sanity and Master groups
    public void verify_login() {                                        // Main test method for login

        logger.info("****** Starting TC_002_LoginTest *****");          // Log start of test

        try {
            // HomePage actions
            HomePage hp = new HomePage(driver);                         // Create HomePage object
            hp.clickMyAccount();                                        // Click on My Account dropdown
            hp.clickLogin();                                            // Click Login link from My Account menu

            // LoginPage actions
            LoginPage lp = new LoginPage(driver);                       // Create LoginPage object
            lp.setEmail(p.getProperty("email"));                        // Enter email from properties file
            lp.setPassword(p.getProperty("password"));                  // Enter password from properties file
            lp.clickLogin();                                            // Click Login button

            // MyAccountPage actions
            MyAccountPage macc = new MyAccountPage(driver);             // Create MyAccountPage object
            boolean targetPage = macc.isMyAccountPageExists();          // Verify if My Account page is displayed

            Assert.assertTrue(targetPage);                              // Assert that user has successfully logged in

        } catch(Exception e) {
            Assert.fail();                                              // Fail test if any exception occurs
        }

        logger.info("****** Finished TC_002_LoginTest *****");          // Log end of test
    }
}
