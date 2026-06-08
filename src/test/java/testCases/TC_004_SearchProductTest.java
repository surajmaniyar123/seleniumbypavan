package testCases;                                                    // Package that stores all test case classes

import org.testng.Assert;                                             // TestNG assertion class to validate test results
import org.testng.annotations.Test;                                    // TestNG annotation to define test methods

import pageObjects.HomePage;                                           // Import HomePage POM class
import pageObjects.SearchPage;                                         // Import SearchPage POM class
import testBase.BaseClass;                                             // Import BaseClass for common setup, teardown, and driver

public class TC_004_SearchProductTest extends BaseClass {              // Test case class for verifying product search, extends BaseClass

    @Test(groups= {"Master"})                                          // TestNG annotation to mark this as a test and assign to "Master" group
    public void verify_pruductSearch() throws InterruptedException {   // Test method to verify product search functionality

        logger.info(" Starting TC_004_SearchProductTest ");            // Log start of the test

        try {                                                          
            HomePage hm = new HomePage(driver);                        // Create HomePage object to interact with home page

            // hm.enterProductName("iPhone");                           // Example of searching "iPhone" (commented out)
            hm.enterProductName("mac");                                 // Enter "mac" in the search textbox

            hm.clickSearch();                                           // Click the search button to perform search

            SearchPage sp = new SearchPage(driver);                     // Create SearchPage object to interact with search results

            sp.isProductExist("MacBook");                               // Check if "MacBook" exists in search results

            Assert.assertEquals(sp.isProductExist("MacBook"), true);    // Assert that "MacBook" is found, test fails if not

        } catch (Exception e) {                                        
            Assert.fail();                                              // Fail the test if any exception occurs
        }

        logger.info(" Finished TC_004_SearchProductTest ");             // Log end of the test
    }

}
