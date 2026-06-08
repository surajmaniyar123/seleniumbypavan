package testCases;                                                    // Package that stores all test case classes

import org.testng.Assert;                                             // TestNG assertion class to validate test results
import org.testng.annotations.Test;                                    // TestNG annotation to define test methods

import pageObjects.AccountRegistrationPage;                             // Import AccountRegistrationPage POM class
import pageObjects.HomePage;                                            // Import HomePage POM class
import testBase.BaseClass;                                              // Import BaseClass for common setup, teardown, and driver

public class TC001_AccountRegistrationTest extends BaseClass {          // Test case class for account registration, extends BaseClass

    @Test(groups={"Regression","Master"})                               // TestNG annotation marking this as part of Regression and Master groups
    public void verify_account_registration() {                          // Main test method for account registration

        logger.info("***** Starting TC001_AccountRegistrationTest  ****"); // Log start of test
        logger.debug("This is a debug log message");                     // Example debug log message

        try {
            HomePage hp = new HomePage(driver);                          // Create HomePage object
            hp.clickMyAccount();                                         // Click My Account dropdown
            logger.info("Clicked on MyAccount Link.. ");                 // Log action

            hp.clickRegister();                                          // Click Register link
            logger.info("Clicked on Register Link.. ");                  // Log action

            AccountRegistrationPage regpage = new AccountRegistrationPage(driver); // Create AccountRegistrationPage object

            logger.info("Providing customer details...");                // Log info about filling form
            regpage.setFirstName(randomeString().toUpperCase());         // Enter random first name in uppercase
            regpage.setLastName(randomeString().toUpperCase());          // Enter random last name in uppercase
            regpage.setEmail(randomeString() + "@gmail.com");            // Enter randomly generated email
            regpage.setTelephone(randomeNumber());                        // Enter random telephone number

            String password = randomeAlphaNumberic();                    // Generate random alphanumeric password
            regpage.setPassword(password);                                // Set password
            regpage.setConfirmPassword(password);                         // Confirm password

            regpage.setPrivacyPolicy();                                   // Accept privacy policy checkbox
            regpage.clickContinue();                                      // Click Continue button to submit registration

            logger.info("Validating expected message..");                 // Log validation step
            String confmsg = regpage.getConfirmationMsg();                // Capture confirmation message
            Assert.assertEquals(confmsg, "Your Account Has Been Created!", "Confirmation message mismatch"); // Validate account creation message

            logger.info("Test passed");                                    // Log test passed message

        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());              // Log exception message
            Assert.fail("Test failed: " + e.getMessage());               // Fail test in case of exception
        } finally {
            logger.info("***** Finished TC001_AccountRegistrationTest *****"); // Log end of test
        }
    }
}
