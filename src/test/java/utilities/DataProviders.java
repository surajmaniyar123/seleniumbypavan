package utilities;                                                      // Package for utility classes (like Data Providers)

import java.io.IOException;                                             // Import for handling IO exceptions
import org.testng.annotations.DataProvider;                              // Import TestNG DataProvider annotation

public class DataProviders {                                             // Class to provide test data for DDT (Data Driven Testing)

    // DataProvider 1 - Provides login data
    @DataProvider(name="LoginData")                                      // Defines a DataProvider named "LoginData"
    public String[][] getData() throws IOException {                      // Method returns a 2D String array with test data
        String path=".\\testData\\Opencart_LoginData.xlsx";              // Path to Excel file containing login data

        ExcelUtility xlutil = new ExcelUtility(path);                     // Create ExcelUtility object to read Excel file

        int totalrows = xlutil.getRowCount("Sheet1");                     // Get total number of rows in Sheet1
        int totalcols = xlutil.getCellCount("Sheet1", 1);                 // Get total number of columns in row 1

        String logindata[][] = new String[totalrows][totalcols];          // Create 2D array to store login data (rows x columns)

        for(int i = 1; i <= totalrows; i++) {                             // Loop through rows (start from 1 to skip header)
            for(int j = 0; j < totalcols; j++) {                          // Loop through columns
                logindata[i-1][j] = xlutil.getCellData("Sheet1", i, j);  // Read cell data from Excel and store in array
            }
        }

        return logindata;                                                 // Return the 2D array to the TestNG DataProvider
    }

    // DataProvider 2 - Placeholder for future data provider
    // DataProvider 3 - Placeholder for future data provider
    // DataProvider 4 - Placeholder for future data provider

}
