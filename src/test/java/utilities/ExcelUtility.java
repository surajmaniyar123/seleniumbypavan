package utilities;                                                         // Package for utility classes

import java.io.File;                                                        // File class to create or check Excel file
import java.io.FileInputStream;                                             // Used to read data from Excel file
import java.io.FileOutputStream;                                            // Used to write data into Excel file
import java.io.IOException;                                                 // Exception handling for IO operations

import org.apache.poi.ss.usermodel.CellStyle;                               // Represents cell styles in Excel
import org.apache.poi.ss.usermodel.DataFormatter;                            // Formatter to read cell data as String
import org.apache.poi.ss.usermodel.FillPatternType;                         // Fill pattern type for cell coloring
import org.apache.poi.ss.usermodel.IndexedColors;                            // Predefined colors for cell styling
import org.apache.poi.xssf.usermodel.XSSFCell;                               // Represents a single Excel cell
import org.apache.poi.xssf.usermodel.XSSFRow;                                // Represents a single Excel row
import org.apache.poi.xssf.usermodel.XSSFSheet;                              // Represents an Excel sheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook;                           // Represents the Excel workbook

public class ExcelUtility {                                                  // Utility class to handle Excel operations

	public FileInputStream fi;                                              // Input stream for reading Excel file
	public FileOutputStream fo;                                             // Output stream for writing Excel file
	public XSSFWorkbook workbook;                                           // Workbook object
	public XSSFSheet sheet;                                                 // Sheet object
	public XSSFRow row;                                                     // Row object
	public XSSFCell cell;                                                   // Cell object
	public CellStyle style;                                                 // Style object for cell formatting
	String path;                                                           // Path of Excel file
	
	public ExcelUtility(String path) {                                      // Constructor accepts Excel file path
		this.path = path;                                                   // Assign file path
	}
	
	public int getRowCount(String sheetName) throws IOException {          // Method to get row count of a sheet
		fi = new FileInputStream(path);                                     // Open Excel file as input stream
		workbook = new XSSFWorkbook(fi);                                     // Load workbook from input stream
		sheet = workbook.getSheet(sheetName);                                // Get sheet by name
		int rowcount = sheet.getLastRowNum();                                 // Get last row index (0-based)
		workbook.close();                                                     // Close workbook
		fi.close();                                                           // Close input stream
		return rowcount;                                                      // Return row count
	}
	
	public int getCellCount(String sheetName, int rownum) throws IOException { // Get number of columns in a row
		fi = new FileInputStream(path);                                     // Open Excel file
		workbook = new XSSFWorkbook(fi);                                     // Load workbook
		sheet = workbook.getSheet(sheetName);                                // Get sheet by name
		row = sheet.getRow(rownum);                                          // Get specified row
		int cellcount = row.getLastCellNum();                                 // Get last cell number
		workbook.close();                                                     // Close workbook
		fi.close();                                                           // Close input stream
		return cellcount;                                                     // Return cell count
	}
	
	public String getCellData(String sheetName, int rownum, int colnum) throws IOException { // Get cell value
		fi = new FileInputStream(path);                                     // Open Excel file
		workbook = new XSSFWorkbook(fi);                                     // Load workbook
		sheet = workbook.getSheet(sheetName);                                // Get sheet
		row = sheet.getRow(rownum);                                          // Get row
		cell = row.getCell(colnum);                                          // Get cell
		
		DataFormatter formatter = new DataFormatter();                       // Create formatter to read cell as String
		String data;                                                          // Variable to store cell data
		try {
			data = formatter.formatCellValue(cell);                          // Format cell value as String
		} catch(Exception e) {
			data = "";                                                        // Return empty string if cell is empty
		}
		workbook.close();                                                     // Close workbook
		fi.close();                                                           // Close input stream
		return data;                                                          // Return cell data
	}
	
	public void setCellData(String sheetName, int rownum, int colnum, String data) throws IOException { // Write data to cell
		File xlfile = new File(path);                                        // Create file object
		if(!xlfile.exists()) {                                               // If Excel file does not exist
			workbook = new XSSFWorkbook();                                    // Create new workbook
			fo = new FileOutputStream(path);                                  // Open output stream
			workbook.write(fo);                                               // Write workbook to file
		}
		
		fi = new FileInputStream(path);                                       // Open file as input stream
		workbook = new XSSFWorkbook(fi);                                       // Load workbook
		
		if(workbook.getSheetIndex(sheetName) == -1)                            // If sheet does not exist
			workbook.createSheet(sheetName);                                   // Create new sheet
		sheet = workbook.getSheet(sheetName);                                  // Get sheet
		
		if(sheet.getRow(rownum) == null)                                       // If row does not exist
			sheet.createRow(rownum);                                           // Create new row
		row = sheet.getRow(rownum);                                            // Get row
		
		cell = row.createCell(colnum);                                         // Create cell
		cell.setCellValue(data);                                               // Set cell value
		fo = new FileOutputStream(path);                                       // Open output stream
		workbook.write(fo);                                                    // Write changes to Excel
		workbook.close();                                                      // Close workbook
		fi.close();                                                            // Close input stream
		fo.close();                                                            // Close output stream
	}
	
	public void fillGreenColor(String sheetName, int rownum, int colnum) throws IOException { // Fill cell with green color
		fi = new FileInputStream(path);                                       // Open Excel file
		workbook = new XSSFWorkbook(fi);                                       // Load workbook
		sheet = workbook.getSheet(sheetName);                                  // Get sheet
		
		row = sheet.getRow(rownum);                                            // Get row
		cell = row.getCell(colnum);                                            // Get cell
		
		style = workbook.createCellStyle();                                    // Create cell style
		style.setFillForegroundColor(IndexedColors.GREEN.getIndex());          // Set green color
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);                // Set fill pattern
		cell.setCellStyle(style);                                              // Apply style to cell
		
		workbook.write(new FileOutputStream(path));                             // Write changes to file
		workbook.close();                                                      // Close workbook
		fi.close();                                                            // Close input stream
	}
	
	public void fillRedColor(String sheetName, int rownum, int colnum) throws IOException { // Fill cell with red color
		fi = new FileInputStream(path);                                       // Open Excel file
		workbook = new XSSFWorkbook(fi);                                       // Load workbook
		sheet = workbook.getSheet(sheetName);                                  // Get sheet
		row = sheet.getRow(rownum);                                            // Get row
		cell = row.getCell(colnum);                                            // Get cell
		
		style = workbook.createCellStyle();                                    // Create cell style
		style.setFillForegroundColor(IndexedColors.RED.getIndex());            // Set red color
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);                // Set fill pattern
		cell.setCellStyle(style);                                              // Apply style to cell
		
		workbook.write(new FileOutputStream(path));                             // Write changes to file
		workbook.close();                                                      // Close workbook
		fi.close();                                                            // Close input stream
	}
	
}
