package testCases;                                                    // Package for storing all test case classes

import org.testng.Assert;                                             // TestNG assertion class for validation
import org.testng.annotations.Test;                                    // TestNG annotation for test methods

import pageObjects.HomePage;                                           // Import HomePage POM class
import pageObjects.LoginPage;                                          // Import LoginPage POM class
import pageObjects.MyAccountPage;                                      // Import MyAccountPage POM class
import testBase.BaseClass;                                             // Import BaseClass for common setup, teardown, and driver
import utilities.DataProviders;                                        // Import custom DataProviders class for Data Driven Testing (DDT)

/*
Data-driven test scenarios:
- Data is valid: login success → test pass → logout, login failed → test fail
- Data is invalid: login success → test fail → logout, login failed → test pass
*/

public class TC003_LoginDDT extends BaseClass {                       // Test case class for login using DDT, extends BaseClass

    @Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups="Datadriven") // TestNG annotation with data provider
    public void verify_loginDDT(String email, String pwd, String exp) throws InterruptedException { // Test method accepts email, password, expected result
        logger.info("***** Starting TC_003_LoginDDT ******");           // Log start of test

        try {
            // HomePage actions
            HomePage hp = new HomePage(driver);                         // Create HomePage object
            hp.clickMyAccount();                                        // Click My Account dropdown
            hp.clickLogin();                                            // Click Login link

            // LoginPage actions
            LoginPage lp = new LoginPage(driver);                       // Create LoginPage object
            lp.setEmail(email);                                         // Enter email from data provider
            lp.setPassword(pwd);                                        // Enter password from data provider
            lp.clickLogin();                                            // Click Login button

            // MyAccountPage actions
            MyAccountPage macc = new MyAccountPage(driver);             // Create MyAccountPage object
            boolean targetPage = macc.isMyAccountPageExists();          // Check if My Account page is displayed

            // Validation based on expected result
            if(exp.equalsIgnoreCase("Valid")) {                          // If test data expects valid login
                if(targetPage == true) {                                 // If login is successful
                    macc.clickLogout();                                  // Logout to clean session
                    Assert.assertTrue(true);                             // Test passes
                } else {
                    Assert.assertTrue(false);                            // Test fails if login failed
                }
            }

            if(exp.equalsIgnoreCase("Invalid")) {                        // If test data expects invalid login
                if(targetPage == true) {                                 // If login succeeded (should fail)
                    macc.clickLogout();                                  // Logout to clean session
                    Assert.assertTrue(false);                            // Test fails
                } else {
                    Assert.assertTrue(true);                             // Test passes if login failed
                }
            }

        } catch(Exception e) {
            Assert.fail();                                              // Fail test if exception occurs
        }

        Thread.sleep(3000);                                             // Wait for 3 seconds for stability
        logger.info("***** Finished TC_003_LoginDDT ******");           // Log end of test
    }
}
