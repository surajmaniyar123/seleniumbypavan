package testCases;                                                    // Package that stores all test case classes

import org.testng.Assert;                                             // TestNG assertion class to validate test results
import org.testng.annotations.Test;                                    // TestNG annotation to define test methods

import pageObjects.HomePage;                                           // Import HomePage POM class
import pageObjects.SearchPage;                                         // Import SearchPage POM class
import testBase.BaseClass;                                             // Import BaseClass for common setup, teardown, and driver

public class TC_005_AddToCartPageTest extends BaseClass {              // Test case class for verifying add-to-cart functionality, extends BaseClass

    @Test(groups= {"Master"})                                          // TestNG annotation to mark this as a test and assign to "Master" group
    public void verify_addToCart() throws InterruptedException {       // Test method to verify adding a product to the cart

        logger.info(" Starting TC_005_AddToCartPageTest ");            // Log start of the test

        try {
            HomePage hp = new HomePage(driver);                        // Create HomePage object to interact with home page

            hp.enterProductName("iPhone");                              // Enter "iPhone" in the search textbox
            hp.clickSearch();                                           // Click the search button to perform search

            SearchPage sp = new SearchPage(driver);                     // Create SearchPage object to interact with search results

            if(sp.isProductExist("iPhone")) {                           // Check if "iPhone" exists in search results
                sp.selectProduct("iPhone");                             // Click on the product to open its details
                sp.setQuantity("2");                                     // Set quantity to 2
                sp.addToCart();                                         // Click Add to Cart button
            }

            Assert.assertEquals(sp.checkConfMsg(), true);               // Assert that confirmation message is displayed after adding to cart

        } catch (Exception e) {
            Assert.fail();                                              // Fail the test if any exception occurs
        }

        logger.info(" Finished TC_005_AddToCartPageTest ");             // Log end of the test
    }

}
