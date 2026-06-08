package pageObjects;                                                  // Package that stores all Page Object classes (POM structure)

import org.openqa.selenium.WebDriver;                                 // Interface used to control the browser
import org.openqa.selenium.WebElement;                                // Represents a single web element on the UI
import org.openqa.selenium.support.FindBy;                            // Annotation used to locate elements using PageFactory

public class ShoppingCartPage extends BasePage {                       // ShoppingCartPage represents the cart page and extends BasePage for reuse

    public ShoppingCartPage(WebDriver driver)                         // Constructor used to initialize this page with WebDriver
    {
        super(driver);                                                // Calls BasePage constructor to assign driver and initialize elements
    }

    //@FindBy(xpath="//button[@aria-expanded='false']")
    @FindBy(xpath="//div[@id='cart']")                                // Locates the cart button or icon on the top menu
    WebElement btnItems;                                              // Stores cart button element

    @FindBy(xpath="//strong[normalize-space()='View Cart']")          // Locates the "View Cart" link in the dropdown
    WebElement lnkViewCart;                                           // Stores View Cart link element

    @FindBy(xpath="//*[@id='content']/div[2]/div/table//strong[text()='Total:']//following::td")
    WebElement lblTotalPrice;                                         // Locates total price value in shopping cart table

    @FindBy(xpath="//a[text()='Checkout']")                           // Locates the "Checkout" button/link
    WebElement btnCheckout;                                           // Stores Checkout button element

    public void clickItemsToNavigateToCart()                          // Method to open the cart dropdown/menu
    {
        btnItems.click();                                             // Clicks the cart button to show cart details
    }

    public void clickViewCart()                                        // Method to navigate to full cart page
    {
        lnkViewCart.click();                                          // Clicks the View Cart link
    }

    public String getTotalPrice()                                      // Method to get total price from cart
    {
        return lblTotalPrice.getText();                                // Returns the text of total price element
    }

    public void clickOnCheckout()                                      // Method to navigate to checkout page
    {
        btnCheckout.click();                                           // Clicks the Checkout button
    }

}
