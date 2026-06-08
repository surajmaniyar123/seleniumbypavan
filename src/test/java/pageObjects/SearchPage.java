package pageObjects;                                                  // Package that stores all Page Object classes (POM structure)

import java.util.List;                                               // Import List interface to store multiple WebElements
import org.openqa.selenium.WebDriver;                                 // Interface used to control the browser
import org.openqa.selenium.WebElement;                                // Represents a single web element on the UI
import org.openqa.selenium.support.FindBy;                            // Annotation used to locate elements using PageFactory

public class SearchPage extends BasePage                               // SearchPage represents the product search result page and extends BasePage for reuse
{   

    public SearchPage(WebDriver driver)                                // Constructor used to initialize this page with WebDriver
    {
        super(driver);                                                // Calls BasePage constructor to assign driver and initialize elements
    }   

    @FindBy(xpath="//*[@id='content']/div[3]//img")                  // Locates all product images in the search results
    List<WebElement> searchProducts;                                   // Stores list of WebElements for all products in search results

    @FindBy(name="quantity")                                           // Locates quantity input field on product page
    WebElement txtquantity;                                            // Stores quantity input element

    @FindBy(xpath="//button[@id='button-cart']")                      // Locates "Add to Cart" button on product page
    WebElement btnaddToCart;                                           // Stores Add to Cart button element

    @FindBy(xpath="//div[contains(text(),'Success: You have added')]")// Locates confirmation message displayed after adding product to cart
    WebElement cnfMsg;                                                 // Stores confirmation message element

    public boolean isProductExist(String productName)                 // Method to check if a specific product exists in search results
    {
        boolean flag=false;                                            // Flag to track product existence
        for(WebElement product:searchProducts)                         // Loop through all product WebElements
        {                
            if(product.getAttribute("title").equals(productName))     // Compare the "title" attribute of each product with the given product name
            {
                flag=true;                                             // Set flag to true if product matches
                break;                                                 // Exit loop once product is found
            }
        }
        return flag;                                                   // Return true if product exists, false otherwise
    }

    public void selectProduct(String productName)                      // Method to click on a specific product from search results
    {
        for(WebElement product:searchProducts)                         // Loop through all product WebElements
        {                
            if(product.getAttribute("title").equals(productName))     // Compare the "title" attribute with the given product name
            {
                product.click();                                       // Click the product if it matches
            }
        }
    }

    public void setQuantity(String qty)                                 // Method to set the quantity of a product
    {
        txtquantity.clear();                                            // Clear the existing quantity value
        txtquantity.sendKeys(qty);                                      // Enter the desired quantity
    }

    public void addToCart()                                            // Method to add the selected product to the cart
    {
        btnaddToCart.click();                                          // Clicks the Add to Cart button
    }

    public boolean checkConfMsg()                                      // Method to check if confirmation message is displayed
    {
        try {
            return cnfMsg.isDisplayed();                               // Returns true if confirmation message is visible
        } catch(Exception e) {
            return false;                                              // Returns false if message not found or exception occurs
        }
    }

}
