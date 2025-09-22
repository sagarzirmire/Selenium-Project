package util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UtilityClass {

	
	// get/read the data from property file
	
	public static String getPropertyFileData(String key) throws IOException {
		

		FileInputStream file= new FileInputStream("application.properties");
		Properties prop = new Properties();
		prop.load(file);
		
		String url=prop.getProperty(key);
		
		
		return url;
	}
	
	
	
public static void datetime(){
		
        // 1.Desktop date and time code gereric code
	
        // Get the current date and time to use in the filename
		
		Date d = new Date();
		
        SimpleDateFormat set= new SimpleDateFormat( "(dd-MM-yyyy)_(HH-mm-ss)");
        String date = set.format(d);
        
}
        //2. Screenshot code 
        

    	public static void captureScreenshot(WebDriver driver,String TCname) throws IOException {
    		

    		Date d = new Date();
    		
            SimpleDateFormat set= new SimpleDateFormat( "(dd-MM-yyyy)_(HH-mm-ss)");
            String date = set.format(d);

    		
    	 File source =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
    		
    	 File destination= new File("D:\\Screenshot of testcase execution\\"+TCname+ "" +date + ".jpg");
    	 
    	 FileHandler.copy(source, destination);
    	 
    	}
    	
    	//3. Switch windows by title (PopUp topic)

    	public static void swithWindowByTitle(WebDriver driver, String exptitle) {
    		
    		Set<String> alladdress= driver.getWindowHandles();
    		
    		for(String singleadd: alladdress) {
    			
    			driver.switchTo().window(singleadd);
    			
    			String acttitle= driver.getTitle();
    			
    			if(acttitle.equals(exptitle)) {
    				
    				
    				System.out.println("Switch to window having title :- "+"  " +acttitle);
    				
    				break; 
    			}
    		}
    		
    	}
    	
    	//4. Excel Sheet Data Reading from excel sheet
    	

    	public static String getDataFromExcel(String path,String sheet,int row, int cell) throws EncryptedDocumentException, IOException {
    		
    	//	String path= "D:\\Seleniumsheet.xlsx"; // path of the folder where excel file present.
    		                                      // We also pass this in argument when u cll this method at time pass the path
    		
    		FileInputStream file= new FileInputStream(path); //path of excelsheet in folder where excel sheet present
    		
    		Workbook wb= WorkbookFactory.create(file);
    		
    		Sheet sh= wb.getSheet("Sheet1"); // name and no of excel sheet
    		
    		Row r=sh.getRow(row); // row no
    		
    		Cell c= r.getCell(cell); // cell no
    		
    		//long data= (long)c.getNumericCellValue();
    		
    		String data= c.getStringCellValue(); // for all type of data in excel 
    		                                    // use single Quote ( ' ) before int type value then it will treat int to string
    		return data;
    		
    	}

    	//5. MouseHover and click
    	
   public static void mouseHoverandClick(WebDriver driver, WebElement hover, WebElement click) {
	   
	   Actions act = new Actions(driver);
	   
	   act.moveToElement(hover).click(click).build().perform();
	   
   }
   
    	//6. Explicit Wait
    	
    	public static void waitForVisibility(WebDriver driver,WebElement element) {
    		
    		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(60));
    		
    		wait.until(ExpectedConditions.visibilityOf(element)); // reference of webelement parameter xpath
    	
    	}
    	
    	
	}
	
	
	
	

