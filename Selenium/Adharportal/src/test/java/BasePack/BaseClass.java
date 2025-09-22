package BasePack;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class BaseClass {

	// In this base class we maintain a code for cross browser testing.
	
	public WebDriver launchChromeBrowser(){
		
	  System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64(138)\\chromedriver-win64\\chromedriver.exe");
	    
	  	WebDriver driver= new ChromeDriver();
		
						//OR
		
//		  WebDriverManager.chromedriver().setup();
//		  WebDriver driver = new ChromeDriver();
		  
		               //OR
//		  
//		 WebDriver driver = WebDriverManager.chromedriver().create(); //it create chrome driver object automatically and return a object reference
								  
	        driver.manage().timeouts().implicitlyWait(60,TimeUnit.SECONDS);
	        driver.manage().window().maximize();
	      
	      return driver;
		
	}
	
	public WebDriver launchEdgeBrowser(){
		
		System.setProperty("webdriver.edge.driver","C:\\Users\\sagar\\Downloads\\Selenium Files\\edgedriver_win64\\msedgedriver.exe");
		
	     WebDriver driver= new EdgeDriver();
	     			
			
								//OR

	     	//WebDriverManager.edgedriver().setup();
	     	//WebDriver driver = new EdgeDriver();

	     					//OR

//WebDriver driver = WebDriverManager.edgedriver().create(); //it create Edge driver object automatically and return a object reference

	     
	      driver.manage().timeouts().implicitlyWait(60,TimeUnit.SECONDS);
	      driver.manage().window().maximize();
		
	      return driver;
	      
	}
	
	public WebDriver launchFirefoxBrowser()	{
		

		System.setProperty("webdriver.edge.driver"," "); // pass the gecko(firefox) driver path
		
	     WebDriver driver= new FirefoxDriver();
	     
	     
			
								//OR

	     		//WebDriverManager.firefoxdriver().setup();
	     		//WebDriver driver = new FirefoxDriver();

	     					//OR

//WebDriver driver = WebDriverManager.firefoxdriver().create(); //it create Firefox driver object automatically and return a object reference

		
	      driver.manage().timeouts().implicitlyWait(60,TimeUnit.SECONDS);
	      driver.manage().window().maximize();
		
	      return driver;
	      
	}
	
}
