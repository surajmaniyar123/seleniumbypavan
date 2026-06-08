package pageObjects;                                                  // Package that contains all Page Object Model (POM) classes

import org.openqa.selenium.WebDriver;                                 // WebDriver interface used to control browser actions
import org.openqa.selenium.WebElement;                                // Represents HTML elements on the web page
import org.openqa.selenium.support.FindBy;                            // Annotation to locate elements using PageFactory
import org.openqa.selenium.support.ui.Select;                         // Used to handle <select> dropdown elements

public class CheckoutPage extends BasePage {                           // Page Object representing the Checkout page in the application
                                                                      // Handles billing, delivery, payment, and order confirmation steps
	
	public CheckoutPage(WebDriver driver)                              // Constructor to initialize checkout page with WebDriver
	{
		super(driver);                                                 // Calls BasePage constructor to reuse driver and initialize elements
	}	
	
	@FindBy(xpath="//input[@id='input-payment-firstname']")            // Locator for billing first name input field
	WebElement txtfirstName;                                           // Stores billing first name field
	
	@FindBy(xpath="//input[@id='input-payment-lastname']")             // Locator for billing last name input field
	WebElement txtlastName;                                            // Stores billing last name field
	
	@FindBy(xpath="//input[@id='input-payment-address-1']")            // Locator for billing address line 1
	WebElement txtaddress1;                                            // Stores address line 1 field
	
	@FindBy(xpath="//input[@id='input-payment-address-2']")            // Locator for billing address line 2 (optional)
	WebElement txtaddress2;                                            // Stores address line 2 field
	
	@FindBy(xpath="//input[@id='input-payment-city']")                 // Locator for billing city input field
	WebElement txtcity;                                                // Stores city field
	
	@FindBy(xpath="//input[@id='input-payment-postcode']")             // Locator for billing postal/zip code field
	WebElement txtpin;                                                 // Stores postal code field
	
	@FindBy(xpath="//select[@id='input-payment-country']")             // Locator for country dropdown
	WebElement drpCountry;                                             // Stores country dropdown element
	
	@FindBy(xpath="//select[@id='input-payment-zone']")                // Locator for state/zone dropdown
	WebElement drpState;                                               // Stores state dropdown element

	@FindBy(xpath="//input[@id='button-payment-address']")             // Continue button after billing address section
	WebElement btncontinueBillingAddress;                               // Stores billing address continue button
	
	@FindBy(xpath="//input[@id='button-shipping-address']")            // Continue button after delivery address section
	WebElement btncontinueDeliveryAddress;                              // Stores delivery address continue button
	
	@FindBy(xpath="//textarea[@name='comment']")                        // Locator for delivery method comment text area
	WebElement txtDeliveryMethod;                                      // Stores delivery comments field
	
	@FindBy(xpath="//input[@id='button-shipping-method']")             // Continue button after delivery method selection
	WebElement btncontinueShippingAddress;                              // Stores shipping method continue button
	
	@FindBy(xpath="//input[@name='agree']")                             // Locator for Terms & Conditions checkbox
	WebElement chkboxTerms;                                            // Stores terms and conditions checkbox
	
	@FindBy(xpath="//input[@id='button-payment-method']")              // Continue button after payment method selection
	WebElement btncontinuePaymentMethod;                                // Stores payment method continue button
	
	@FindBy(xpath="//strong[text()='Total:']//following::td")           // Locator for total order price before confirmation
	WebElement lblTotalPrice;                                          // Stores total price label
	
	@FindBy(xpath="//input[@id='button-confirm']")                     // Confirm order button
	WebElement btnConfOrder;                                           // Stores confirm order button
	
	@FindBy(xpath="//*[@id='content']/h1")                              // Locator for order confirmation success message
	WebElement lblOrderConMsg;                                         // Stores order placed confirmation message

	public void setfirstName(String firstName) {                        // Sets billing first name
		txtfirstName.sendKeys(firstName);                               // Enters first name into input field
	}

	public void setlastName(String lastName) {                          // Sets billing last name
		txtlastName.sendKeys(lastName);                                 // Enters last name into input field
	}

	public void setaddress1(String address1) {                          // Sets primary billing address
		txtaddress1.sendKeys(address1);                                 // Enters address line 1
	}

	public void setaddress2(String address2) {                          // Sets secondary billing address (optional)
		txtaddress2.sendKeys(address2);                                 // Enters address line 2
	}

	public void setcity(String city) {                                  // Sets billing city
		txtcity.sendKeys(city);                                         // Enters city name
	}

	public void setpin(String pin) {                                    // Sets postal/zip code
		txtpin.sendKeys(pin);                                           // Enters postal code
	}

	public void setCountry(String Country) {                            // Selects billing country from dropdown
		new Select(drpCountry).selectByVisibleText(Country);            // Uses Select class to choose country
	}

	public void setState(String State) {                                // Selects billing state from dropdown
		new Select(drpState).selectByVisibleText(State);               // Uses Select class to choose state
	}
	
	public void clickOnContinueAfterBillingAddress()                    // Proceeds after entering billing address
	{
		btncontinueBillingAddress.click();                              // Clicks continue button
	}
	
	public void clickOnContinueAfterDeliveryAddress()                   // Proceeds after confirming delivery address
	{
		btncontinueDeliveryAddress.click();                             // Clicks continue button
	}
	
	public void setDeliveryMethodComment(String deliverymsg)            // Adds optional delivery instructions
	{
		txtDeliveryMethod.sendKeys(deliverymsg);                        // Enters delivery comment
	}
	
	public void clickOnContinueAfterDeliveryMethod()                    // Proceeds after selecting delivery method
	{
		btncontinueShippingAddress.click();                             // Clicks continue button
	}
	
	public void selectTermsAndConditions()                               // Accepts mandatory terms and conditions
	{
		chkboxTerms.click();                                            // Checks the terms & conditions checkbox
	}
	
	public void clickOnContinueAfterPaymentMethod()                     // Proceeds after selecting payment method
	{
		btncontinuePaymentMethod.click();                               // Clicks continue button
	}
	
	public String getTotalPriceBeforeConfOrder()                        // Retrieves total price before confirming order
	{
		return lblTotalPrice.getText();                                 // Returns total price text (example: $207.00)
	}
	
	public void clickOnConfirmOrder() {                                 // Confirms the order
		btnConfOrder.click();                                           // Clicks confirm order button
	}
	
	public boolean isOrderPlaced() throws InterruptedException          // Verifies whether order is successfully placed
	{
		try
		{
			driver.switchTo().alert().accept();                         // Handles alert if it appears
			Thread.sleep(2000);                                         // Waits for alert handling to complete
			btnConfOrder.click();                                       // Re-clicks confirm order if required
			Thread.sleep(3000);                                         // Waits for confirmation page to load
			
			if(lblOrderConMsg.getText().equals("Your order has been placed!")) // Validates success message
				return true;                                            // Order placed successfully
			else
				return false;                                           // Order placement failed
		}
		catch(Exception e)
		{
			return false;                                               // Returns false if any exception occurs
		}
	}
}
