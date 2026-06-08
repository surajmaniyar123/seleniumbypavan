package testCases;                                                    // Package that stores all test case classes

import org.testng.annotations.Test;                                    // TestNG annotation to define test methods
import org.testng.asserts.SoftAssert;                                   // TestNG SoftAssert for soft assertions

import pageObjects.AccountRegistrationPage;                             // Import AccountRegistrationPage POM class
import pageObjects.CheckoutPage;                                        // Import CheckoutPage POM class
import pageObjects.HomePage;                                            // Import HomePage POM class
import pageObjects.LoginPage;                                           // Import LoginPage POM class
import pageObjects.MyAccountPage;                                       // Import MyAccountPage POM class
import pageObjects.SearchPage;                                          // Import SearchPage POM class
import pageObjects.ShoppingCartPage;                                    // Import ShoppingCartPage POM class
import testBase.BaseClass;                                              // Import BaseClass for driver setup and common functions

public class TC_006_EndToEndTest extends BaseClass {                    // Test case class for end-to-end workflow, extends BaseClass

    @Test(groups= {"Master"})                                           // TestNG annotation for test, part of "Master" group
    public void endToendTest() throws InterruptedException {            // Main test method for end-to-end scenario

        SoftAssert myassert = new SoftAssert();                         // Create SoftAssert object to allow multiple validations without stopping the test

        // ---------------- Account Registration ----------------
        System.out.println("Account Registration................");   // Print log for account registration step
        HomePage hp = new HomePage(driver);                             // Create HomePage object
        hp.clickMyAccount();                                            // Click on My Account dropdown
        hp.clickRegister();                                             // Click on Register link

        AccountRegistrationPage regpage = new AccountRegistrationPage(driver); // Create AccountRegistrationPage object
        regpage.setFirstName(randomeString().toUpperCase());           // Enter random first name in uppercase
        regpage.setLastName(randomeString().toUpperCase());            // Enter random last name in uppercase

        String email = randomeString() + "@gmail.com";                 // Generate random email
        regpage.setEmail(email);                                        // Enter generated email

        regpage.setTelephone("1234567");                                // Enter telephone number
        regpage.setPassword("test123");                                  // Enter password
        regpage.setConfirmPassword("test123");                           // Confirm password
        regpage.setPrivacyPolicy();                                      // Accept privacy policy checkbox
        regpage.clickContinue();                                         // Click Continue button to submit registration
        Thread.sleep(3000);                                              // Wait for 3 seconds for page to load

        String confmsg = regpage.getConfirmationMsg();                   // Capture account creation confirmation message
        System.out.println(confmsg);                                     // Print confirmation message

        myassert.assertEquals(confmsg, "Your Account Has Been Created!"); // Soft assert to validate account creation

        MyAccountPage mc = new MyAccountPage(driver);                    // Create MyAccountPage object
        mc.clickLogout();                                                // Logout from newly created account
        Thread.sleep(3000);                                              // Wait for 3 seconds after logout

        // ---------------- Login ----------------
        System.out.println("Login to application...............");      // Log login step
        hp.clickMyAccount();                                             // Click My Account dropdown
        hp.clickLogin();                                                 // Click Login link

        LoginPage lp = new LoginPage(driver);                             // Create LoginPage object
        lp.setEmail(email);                                               // Enter previously registered email
        lp.setPassword("test123");                                        // Enter password
        lp.clickLogin();                                                  // Click Login button

        System.out.println("Going to My Account Page? " + mc.isMyAccountPageExists()); // Print if My Account page is displayed
        myassert.assertEquals(mc.isMyAccountPageExists(), true);          // Validate successful login using My Account page presence

        // ---------------- Search & Add Product to Cart ----------------
        System.out.println("search & add product to cart..............."); // Log product search step
        hp.enterProductName(p.getProperty("searchProductName"));          // Enter product name from properties file
        hp.clickSearch();                                                 // Click search button

        SearchPage sp = new SearchPage(driver);                           // Create SearchPage object

        if(sp.isProductExist(p.getProperty("searchProductName"))) {       // Check if product exists in search results
            sp.selectProduct(p.getProperty("searchProductName"));         // Select the product
            sp.setQuantity("2");                                          // Set quantity to 2
            sp.addToCart();                                               // Add product to cart
        }

        Thread.sleep(3000);                                               // Wait for 3 seconds after adding to cart
        System.out.println("Added product to cart ? " + sp.checkConfMsg()); // Log confirmation message
        myassert.assertEquals(sp.checkConfMsg(), true);                  // Validate that product was added to cart

        // ---------------- Shopping Cart ----------------
        System.out.println("Shopping cart...............");               // Log shopping cart step
        ShoppingCartPage sc = new ShoppingCartPage(driver);               // Create ShoppingCartPage object
        sc.clickItemsToNavigateToCart();                                   // Click cart icon to open dropdown
        sc.clickViewCart();                                                // Click View Cart link
        Thread.sleep(3000);                                               // Wait for 3 seconds

        String totprice = sc.getTotalPrice();                              // Capture total price from cart
        System.out.println("total price is shopping cart: " + totprice);  // Print total price
        myassert.assertEquals(totprice, "$246.40");                        // Validate total price in cart
        sc.clickOnCheckout();                                              // Navigate to checkout page
        Thread.sleep(3000);                                               // Wait for checkout page to load

        // ---------------- Checkout Product ----------------
        System.out.println("Checkout Product...............");            // Log checkout step
        CheckoutPage ch = new CheckoutPage(driver);                       // Create CheckoutPage object

        ch.setfirstName(randomeString().toUpperCase());                   // Enter first name
        Thread.sleep(1000);                                               // Wait 1 second
        ch.setlastName(randomeString().toUpperCase());                    // Enter last name
        Thread.sleep(1000);                                               // Wait 1 second
        ch.setaddress1("address1");                                        // Enter address line 1
        Thread.sleep(1000);                                               // Wait 1 second
        ch.setaddress2("address2");                                        // Enter address line 2
        Thread.sleep(1000);                                               // Wait 1 second
        ch.setcity("Delhi");                                               // Enter city
        Thread.sleep(1000);                                               // Wait 1 second
        ch.setpin("500070");                                               // Enter postal code
        Thread.sleep(1000);                                               // Wait 1 second
        ch.setCountry("India");                                            // Select country from dropdown
        Thread.sleep(1000);                                               // Wait 1 second
        ch.setState("Delhi");                                              // Select state from dropdown
        Thread.sleep(1000);                                               // Wait 1 second
        ch.clickOnContinueAfterBillingAddress();                           // Continue after billing address
        Thread.sleep(1000);                                               // Wait 1 second
        ch.clickOnContinueAfterDeliveryAddress();                          // Continue after delivery address
        Thread.sleep(1000);                                               // Wait 1 second
        ch.setDeliveryMethodComment("testing...");                         // Add delivery method comment
        Thread.sleep(1000);                                               // Wait 1 second
        ch.clickOnContinueAfterDeliveryMethod();                           // Continue after delivery method
        Thread.sleep(1000);                                               // Wait 1 second
        ch.selectTermsAndConditions();                                     // Select terms and conditions checkbox
        Thread.sleep(1000);                                               // Wait 1 second
        ch.clickOnContinueAfterPaymentMethod();                             // Continue after payment method
        Thread.sleep(2000);                                               // Wait 2 seconds

        String total_price_inOrderPage = ch.getTotalPriceBeforeConfOrder(); // Capture total price before order confirmation
        System.out.println("total price in confirmed order page:" + total_price_inOrderPage); // Print total price
        myassert.assertEquals(total_price_inOrderPage, "$207.00");         // Validate total price on checkout page

        // ---------------- Confirm Order (optional, requires SMTP) ----------------
        /*
        ch.clickOnConfirmOrder();                                           // Click Confirm Order button
        Thread.sleep(3000);                                                 // Wait 3 seconds
        boolean orderconf = ch.isOrderPlaced();                              // Check if order is placed
        System.out.println("Is Order Placed? " + orderconf);                // Print order confirmation
        myassert.assertEquals(ch.isOrderPlaced(), true);                    // Validate order is placed
        */

        myassert.assertAll();                                               // Conclude soft assertions and report any failures
    }

}
