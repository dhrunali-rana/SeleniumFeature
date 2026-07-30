package Features;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


import io.github.bonigarcia.wdm.WebDriverManager;

public class UploadDownload {

	public static void main(String[] args) throws IOException {
		String fruitName = "Apple";
		String fileName = "C://Users/DHRUNALI RANA/Downloads/download.xlsx";
		String updatedValue = "603";
		WebDriverManager.chromedriver().create();
		WebDriver driver = new ChromeDriver();
		//driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
		//download
		driver.findElement(By.id("downloadButton")).click();
		
		//edit excel 
		int col =getColumnNumber(fileName,"price");			
		int row = getRowNumber(fileName,"Apple");			
		Assert.assertTrue(updateCell(fileName,row,col,updatedValue));
		
		//upload
		WebElement upload = driver.findElement(By.cssSelector("input[type='file']"));
		upload.sendKeys(fileName);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		//wait for success message to show up and wait for disappear
		By toastLocator = By.cssSelector("div[role='alert'] div:nth-child(2)");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(toastLocator));
		String toastText = driver.findElement(toastLocator).getText();
		System.out.println(toastText);
		Assert.assertEquals("Updated Excel Data Successfully.",toastText);
		wait.until(ExpectedConditions.invisibilityOfElementLocated(toastLocator));
		
		//verify updated excel data 
		String PriceColumn = driver.findElement(By.xpath("//div[text()='Price']")).getAttribute("data-column-id");
		String actualPrice = driver.findElement(By.xpath("//div[text()='"+fruitName+"']/parent::div/parent::div/div[@id='cell-"+PriceColumn+"-undefined']")).getText();	
		System.out.println(actualPrice);
		Assert.assertEquals("345", actualPrice);		
	}
	
	private static boolean updateCell(String fileName, int row, int col, String updatedValue) throws IOException {		
		ArrayList<String> a=new ArrayList<String>();				
		FileInputStream fis=new FileInputStream(fileName);		
		XSSFWorkbook workbook=new XSSFWorkbook(fis);		
		XSSFSheet sheet=workbook.getSheet("Sheet1");		
		Row rowField = sheet.getRow(row-1);		
		Cell cellField = rowField.getCell(col-1);		
		cellField.setCellValue(updatedValue);		
		FileOutputStream fos= new FileOutputStream(fileName);		
		workbook.write(fos);		
		workbook.close();		
		fis.close();		
		return true;																									
	}
	private static int getRowNumber(String fileName, String text) throws IOException {				
		ArrayList<String> a=new ArrayList<String>();				
		FileInputStream fis=new FileInputStream(fileName);		
		XSSFWorkbook workbook=new XSSFWorkbook(fis);		
		XSSFSheet sheet=workbook.getSheet("Sheet1");	//Identify Testcases coloum by scanning the entire 1st row
		Iterator<Row>  rows= sheet.iterator();	
		{// sheet is collection of rows		
			int k =1;		
			int rowIndex= -1;		
			while(rows.hasNext()) 	
			{			
				Row row = rows.next();			
				Iterator<Cell> cells=row.cellIterator();						
				while(cells.hasNext())			
					{								
						Cell cell = cells.next();				
						if(cell.getCellType()== CellType.STRING &&  cell.getStringCellValue().equalsIgnoreCase(text))				
							{					
								rowIndex=k;
							}
					}			
				k++;					
			}				
		return rowIndex;
		}
	}
	
	
	private static int getColumnNumber(String fileName, String colName) throws IOException {		
		ArrayList<String> a=new ArrayList<String>();				
		FileInputStream fis=new FileInputStream(fileName);		
		XSSFWorkbook workbook=new XSSFWorkbook(fis);		
		XSSFSheet sheet=workbook.getSheet("Sheet1");		//Identify Testcases coloum by scanning the entire 1st row
		Iterator<Row>  rows= sheet.iterator();    // sheet is collection of rows		
		Row firstrow= rows.next();		
		Iterator<Cell> ce=firstrow.cellIterator();   //row is collection of cells		
		int k=1;		
		int coloumn = 0;		
		while(ce.hasNext())		{		
			Cell value=ce.next();
			if(value.getStringCellValue().equalsIgnoreCase(colName))		
				{		
					coloumn=k;
				}
				k++;		
			}		
				System.out.println(coloumn);
				return coloumn;	
	}
}
	
