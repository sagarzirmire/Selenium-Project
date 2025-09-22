package test_pack;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pom_pack.Naukri_Home_page_POM;
import pom_pack.Naukri_login_POM;

import org.testng.annotations.AfterMethod;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;

public class NaukriTestClass1 {
	
	// these 2 objects need again and again so we delcare this globally
	
	WebDriver driver;
	Naukri_Home_page_POM homepage;
	 

	@BeforeClass
	public void beforeclass() {
		

		    System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			
			driver= new ChromeDriver();
			
			
			driver.get("https://www.naukri.com/");
		     
		   
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
			homepage= new Naukri_Home_page_POM(driver); // we no need to create object again and again for other testcases
			
	}
	
	@BeforeMethod
	
	public void beforemethod() throws InterruptedException {
		
		  Thread.sleep(5000);
	Naukri_login_POM profile= new Naukri_login_POM(driver); 
	
	   profile.firstloginbtn();
	   profile.naukriusername();
	   profile.naukripassword();
	   profile.secondloginbtn();
	}
	
	
	@Test
	
	public void test1() throws InterruptedException {
	
		  Thread.sleep(5000);
	     //testcase 1 --verify_search_functionality
		
		homepage.Clickonsearchbar();
		homepage.entrekeyword();
		homepage.clickonsearchbtn();
		
	}

	@Test
	
	public void test2() throws InterruptedException {
		  Thread.sleep(5000);
		//test case 2---- verify presence of complete profile button fucntionality
		
		homepage.presenceofcompleteprofile();
	}
	
	
	@AfterMethod
	
	public void aftermethod() throws InterruptedException {
		
		  Thread.sleep(5000);
   	 homepage.clickonprofiletab();
   	 homepage.clickonlogoutbtn();
   	 
	}

    @AfterClass
    
    
    public void afterclass() throws InterruptedException {
    	
    	  Thread.sleep(5000);
   
    	  driver.close();
    	
    	
    }
	
  
}
