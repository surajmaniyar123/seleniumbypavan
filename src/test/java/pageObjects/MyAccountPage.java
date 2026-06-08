package pageObjects;                                                  // Package that stores all Page Object classes (POM structure)

import org.openqa.selenium.WebDriver;                                 // Interface used to control the browser
import org.openqa.selenium.WebElement;                                // Represents a single web element on the UI
import org.openqa.selenium.support.FindBy;                            // Annotation used to locate elements using PageFactory

public class MyAccountPage extends BasePage {                          // MyAccountPage represents the OpenCart My Account Page and extends BasePage for reuse

    public MyAccountPage(WebDriver driver)                            // Constructor used to initialize this page with WebDriver
    {
        super(driver);                                                // Calls BasePage constructor to assign driver and initialize elements
    }

    @FindBy(xpath = "//h2[text()='My Account']")                      // Locates the "My Account" heading on the page
    WebElement msgHeading;                                             // Stores My Account page heading element

    @FindBy(xpath = "//div[@class='list-group']//a[text()='Logout']") // Locates the "Logout" link on My Account page
    WebElement lnkLogout;                                              // Stores Logout link element

    public boolean isMyAccountPageExists()                             // Method to check if My Account page is displayed
    {
        try {
            return msgHeading.isDisplayed();                           // Returns true if heading is visible
        } catch (Exception e) {
            return false;                                              // Returns false if heading not found or exception occurs
        }
    }

    public void clickLogout()                                          // Method to perform logout
    {
        lnkLogout.click();                                             // Clicks the Logout link to log the user out
    }

}
