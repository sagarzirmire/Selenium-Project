package NaukriTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;


import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import BasePack.BaseClass;
import NaukriPOM.Naukri_Home_page_POM;
import NaukriPOM.Naukri_login_POM;
import util.UtilityClass;

public class NaukriTestClass1 extends BaseClass{
	
	// these 2 objects need again and again so we delcare this globally
	
	 WebDriver driver; // this webdriver reference is used for other method calling multiple times i.e why we declare webdriver globally for reuse purpose
	
	Naukri_Home_page_POM homepage;
	
	//Naukri_login_POM loginpage;
	 
	// for cross browser testing we writer this below code in @BeforeTest 
	// Parameters is used to link the testng suite with test class
	
	@Parameters("browser")
    @BeforeTest
    public void BeforeTest(String browser) {
		
		if(browser.equalsIgnoreCase("chrome"))
		{
			
		  driver= launchChromeBrowser(); // webdriver is return type of lauch browser method
		}
		
		if(browser.equalsIgnoreCase("edge"))
		{
			
			driver= launchEdgeBrowser();    // webdriver is return type of lauch browser method
		}
	}
    
	@BeforeClass
	public void beforeclass() throws IOException {
			
			
			//String website=UtilityClass.getPropertyFileData("Testurl");
			
			                  //or 
			
			// directly call the method into driver.get --Testurl is key and we store a value www.naukri.com as value in properties file
			
			
			driver.get(UtilityClass.getPropertyFileData("Testurl"));
		  
			driver.manage().timeouts().implicitlyWait(60,TimeUnit.SECONDS);
			
			homepage = new Naukri_Home_page_POM(driver); // we no need to create object again and again for other testcases
			 
	}
	
	@BeforeMethod
	
	public void beforemethod() throws InterruptedException, EncryptedDocumentException, IOException {
		
		 
		 Naukri_login_POM	 loginpage= new Naukri_login_POM(driver);
	
	loginpage.firstloginbtn();
	loginpage.naukriusername(UtilityClass.getDataFromExcel("D:\\Seleniumsheet.xlsx","Sheet1",11, 0));
	loginpage.naukripassword(UtilityClass.getDataFromExcel("D:\\Seleniumsheet.xlsx","Sheet1",13, 0));
	//loginpage.getSecondloginbtnElement();
	   
	  
	   UtilityClass.waitForVisibility(driver, loginpage.getSecondloginbtnElement());
	   
	   loginpage.getSecondloginbtnElement().click();
	}
	
	@Test
	
	public void test1()  {
	

	     //testcase 1 --verify_search_functionality
		
		 
		homepage.Clickonsearchbar();
		homepage.entrekeyword();
		homepage.clickonsearchbtn();
	}

	@Test
	
	public void test2() throws InterruptedException  {
		
		
		//test case 2---- verify presence of complete profile button fucntionality
		
		homepage.presenceofcompleteprofile();
		
		
	}
	
	
	@AfterMethod
	
	public void aftermethod() throws IOException  {
		
     //UtilityClass.captureScreenshot(driver, "Testcase1");
   	 homepage.clickonprofiletab();
   	 homepage.clickonlogoutbtn();
   	 
	}

    @AfterClass
    
    
    public void afterclass()  {
    	
   
    	  driver.close();
    	
    	
    }
	
  
}
