package pageObjects;                                                  // Package that contains all Page Object Model (POM) classes

import org.openqa.selenium.WebDriver;                                 // WebDriver interface used to control browser actions
import org.openqa.selenium.WebElement;                                // Represents HTML elements on the web page
import org.openqa.selenium.support.FindBy;                            // Annotation to locate elements using PageFactory

public class AccountRegistrationPage extends BasePage {               // Page Object class for Account Registration page
	
	public AccountRegistrationPage(WebDriver driver)                  // Constructor to initialize page with WebDriver instance
	{
		super(driver);                                                 // Calls BasePage constructor to set driver and initialize elements
	}

	@FindBy(xpath="//input[@id='input-firstname']")                    // Locator for First Name input field
	WebElement txtFirstname;                                           // Stores First Name text box element

	@FindBy(xpath="//input[@id='input-lastname']")                     // Locator for Last Name input field
	WebElement txtLasttname;                                           // Stores Last Name text box element

	@FindBy(xpath="//input[@id='input-email']")                        // Locator for Email input field
	WebElement txtEmail;                                               // Stores Email text box element

	@FindBy(xpath="//input[@id='input-telephone']")                    // Locator for Telephone input field
	WebElement txtTelephone;                                           // Stores Telephone text box element

	@FindBy(xpath="//input[@id='input-password']")                     // Locator for Password input field
	WebElement txtPassword;                                            // Stores Password text box element

	@FindBy(xpath="//input[@id='input-confirm']")                      // Locator for Confirm Password input field
	WebElement txtConfirmPassword;                                     // Stores Confirm Password text box element

	@FindBy(xpath="//input[@name='agree']")                             // Locator for Privacy Policy checkbox
	WebElement chkdPolicy;                                             // Stores Privacy Policy checkbox element

	@FindBy(xpath="//input[@value='Continue']")                        // Locator for Continue button on registration form
	WebElement btnContinue;                                            // Stores Continue button element

	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']") // Locator for success confirmation message
	WebElement msgConfirmation;                                        // Stores account creation confirmation message

	public void setFirstName(String fname) {                           // Enters first name provided by test data
		txtFirstname.sendKeys(fname);                                  // Types first name into input field
	}

	public void setLastName(String lname) {                            // Enters last name provided by test data
		txtLasttname.sendKeys(lname);                                  // Types last name into input field
	}

	public void setEmail(String email) {                               // Enters email address provided by test data
		txtEmail.sendKeys(email);                                      // Types email into input field
	}

	public void setTelephone(String tel) {                             // Enters telephone number provided by test data
		txtTelephone.sendKeys(tel);                                    // Types telephone number into input field
	}

	public void setPassword(String pwd) {                              // Enters password provided by test data
		txtPassword.sendKeys(pwd);                                     // Types password into input field
	}

	public void setConfirmPassword(String pwd) {                       // Enters confirm password to validate password match
		txtConfirmPassword.sendKeys(pwd);                              // Types confirm password into input field
	}

	public void setPrivacyPolicy() {                                   // Accepts mandatory privacy policy agreement
		chkdPolicy.click();                                            // Clicks the privacy policy checkbox
	}

	public void clickContinue() {                                      // Submits the registration form
		
		btnContinue.click();                                           // Solution 1: Standard click (preferred and simplest)
		
		// btnContinue.submit();                                       // Solution 2: Submits form (works only if button is inside form)
		
		// Actions act = new Actions(driver);                           // Solution 3: Uses mouse action when normal click fails
		// act.moveToElement(btnContinue).click().perform();
		
		// JavascriptExecutor js = (JavascriptExecutor) driver;         // Solution 4: JavaScript click (useful for hidden elements)
		// js.executeScript("arguments[0].click();", btnContinue);
		
		// btnContinue.sendKeys(Keys.RETURN);                           // Solution 5: Simulates pressing Enter key
		
		// WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Solution 6: Waits until button is clickable
		// mywait.until(ExpectedConditions.elementToBeClickable(btnContinue)).click();
	}

	public String getConfirmationMsg() {                                // Retrieves success message after account creation
		try {
			return msgConfirmation.getText();                          // Returns confirmation message text
		} catch (Exception e) {
			return e.getMessage();                                     // Returns error message if confirmation not found
		}
	}
}
