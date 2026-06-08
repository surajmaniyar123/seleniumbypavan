package pageObjects;                                                  // Package that stores all Page Object classes (POM structure)

import org.openqa.selenium.WebDriver;                                 // Interface used to control the browser
import org.openqa.selenium.WebElement;                                // Represents a single web element on the UI
import org.openqa.selenium.support.FindBy;                            // Annotation used to locate elements using PageFactory

public class HomePage extends BasePage {                               // HomePage represents the OpenCart Home Page and extends BasePage for reuse

	public HomePage(WebDriver driver)                                  // Constructor used to initialize this page with WebDriver
	{
		super(driver);                                                 // Calls BasePage constructor to assign driver and initialize elements
	}

	@FindBy(xpath="//span[normalize-space()='My Account']")            // Locates the "My Account" dropdown menu on home page
	WebElement lnkMyaccount;                                           // Stores My Account web element

	@FindBy(xpath="//a[normalize-space()='Register']")                 // Locates the "Register" link inside My Account dropdown
	WebElement lnkRegister;                                            // Stores Register web element

	@FindBy(linkText = "Login")                                        // Locates the "Login" link using visible link text
	WebElement linkLogin;                                              // Stores Login web element

	@FindBy(xpath="//input[@placeholder='Search']")                    // Locates the search input field for product search
	WebElement txtSearchbox;                                           // Stores search text box element

	@FindBy(xpath="//div[@id='search']//button[@type='button']")       // Locates the search button next to search input
	WebElement btnSearch;                                              // Stores search button element

	public void clickMyAccount()                                       // Action method to open My Account dropdown
	{
		lnkMyaccount.click();                                          // Clicks on My Account menu
	}

	public void clickRegister()                                        // Action method to navigate to Registration page
	{
		lnkRegister.click();                                           // Clicks on Register link
	}

	public void clickLogin()                                           // Action method to navigate to Login page
	{
		linkLogin.click();                                             // Clicks on Login link
	}

	public void enterProductName(String pName)                         // Accepts product name from test and prepares search
	{
		txtSearchbox.sendKeys(pName);                                  // Enters the product name into search field
	}

	public void clickSearch()                                          // Action method to trigger product search
	{
		btnSearch.click();                                             // Clicks the search button
	}

}
