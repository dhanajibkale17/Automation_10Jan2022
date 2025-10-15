package javaPackage;

import java.io.File;
import java.io.FileInputStream;
import java.util.concurrent.TimeUnit;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadingExcel {

	public static void main(String[] args) throws Exception {

		// Specify the location of excel file
		File src = new File("C:\\Users\\shamm\\Desktop\\ExcelData\\Demo.xlsx");

		// Load File
		FileInputStream fis = new FileInputStream(src);
		// Load Workbook
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		// Load Worksheet
		XSSFSheet sh = wb.getSheet("DemoSheet");
		// Print the loaded sheet name
		System.out.println(sh.getSheetName());
		// Print Username from Excel sheet
		System.out.println(sh.getRow(0).getCell(0).getStringCellValue());

		// Print p4 from Excel sheet
		System.out.println(sh.getRow(4).getCell(1).getStringCellValue());

		// Print Total number of rows - 1st way
		System.out.println("Total rows :- " + sh.getPhysicalNumberOfRows());

		// Print Total number of rows - 2nd way
		System.out.println(sh.getLastRowNum()); // Indexing - 5
		System.out.println(sh.getFirstRowNum()); // Indexing - 0
		int rows = (sh.getLastRowNum() - sh.getFirstRowNum()) + 1;
		System.out.println("Total Rows :- " + rows);

		// Print total number of rows - 3rd way
		System.out.println("Total Rows :- " + (sh.getLastRowNum() + 1));

		// Print total number of columns - 1st way
		System.out.println("Total Columns :- " + sh.getRow(0).getPhysicalNumberOfCells());

		// Print total number of columns - 2nd way
		System.out.println("Total Columns :- " + sh.getRow(5).getLastCellNum());

		// Print total number of columns - 3rd way
		int columns = sh.getRow(0).getLastCellNum();
		System.out.println("Total Columns :- " + columns);

		// Print all cell values in excel sheet
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < columns; j++) {
				System.out.println(sh.getRow(i).getCell(j).getStringCellValue());
			}
		}

		// Setting the property of chrome browser and passing chromedriver path
		System.setProperty("webdriver.chrome.driver", "D:\\Data\\javaWorkspace\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(); // Launching Browser Instance
		driver.manage().window().maximize(); // Maximize the Window
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get("https://www.facebook.com/"); // Open URL

		// Enter Username using Excel Sheet
		String a = sh.getRow(0).getCell(0).getStringCellValue();
		driver.findElement(By.id("email")).sendKeys(a);
	}
}
