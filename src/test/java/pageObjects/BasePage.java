package pageObjects;                                                  // Package that contains all Page Object Model (POM) classes

import org.openqa.selenium.WebDriver;                                 // WebDriver interface used to control the browser
import org.openqa.selenium.support.PageFactory;                       // PageFactory initializes @FindBy elements automatically

public class BasePage {                                               // Parent class for all Page Object classes (common setup)

	WebDriver driver;                                                 // Single WebDriver instance shared across all page classes
	
	public BasePage(WebDriver driver)                                 // Constructor used by child page classes
	{
		this.driver = driver;                                         // Stores driver so child pages don’t create new instances
		PageFactory.initElements(driver, this);                        // Scans child class, finds @FindBy, and initializes WebElements
	}
}
