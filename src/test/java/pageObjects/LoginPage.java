package pageObjects;                                                   // Package that contains all Page Object Model (POM) classes

import org.openqa.selenium.WebDriver;                                  // WebDriver interface to control browser actions
import org.openqa.selenium.WebElement;                                 // Represents a web element on the web page
import org.openqa.selenium.support.FindBy;                             // Annotation used by PageFactory to locate elements

public class LoginPage extends BasePage {                               // LoginPage POM class representing the Login page, extends BasePage

	public LoginPage(WebDriver driver) {                                // Constructor that accepts WebDriver instance
		super(driver);                                                  // Passes driver to BasePage to initialize PageFactory elements
	}

	@FindBy(xpath = "//input[@id='input-email']")                       // Locates the Email Address input field on Login page
	WebElement txtEmailAddress;                                         // Stores Email input WebElement

	@FindBy(xpath = "//input[@id='input-password']")                    // Locates the Password input field on Login page
	WebElement txtPassword;                                             // Stores Password input WebElement

	@FindBy(xpath = "//input[@value='Login']")                          // Locates the Login button using its value attribute
	WebElement btnLogin;                                                // Stores Login button WebElement

	public void setEmail(String email) {                                // Method to enter email address into Email field
		txtEmailAddress.sendKeys(email);                                 // Types the provided email into Email input box
	}

	public void setPassword(String pwd) {                               // Method to enter password into Password field
		txtPassword.sendKeys(pwd);                                       // Types the provided password into Password input box
	}

	public void clickLogin() {                                          // Method to click the Login button
		btnLogin.click();                                                // Clicks on Login button to submit login form
	}

}
