package Testing_Assignment;


import java.awt.AWTException;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PopUp_child_browser {

	public static void main(String[] args) throws InterruptedException, AWTException {
		
		

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		// open google web browser
		
		driver.get("https://www.naukri.com/");
		
         // driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		   WebElement remote =driver.findElement(By.xpath("//span[@title='Remote']"));
	
		  JavascriptExecutor js=  (JavascriptExecutor)driver;
			js.executeScript("window.scrollBy(0,500)");
		
		   Thread.sleep(3000);
		   
			remote.click();
		
			   Thread.sleep(3000);
			   
         	WebElement mncbtn=driver.findElement(By.xpath("//span[text()='MNC']"));
         	mncbtn.click();
	
		  
            Thread.sleep(3000);
            
		    Set<String> addr=driver.getWindowHandles();
		    System.out.println(addr);
		    
		    ArrayList<String> list= new ArrayList<String>(addr);
		    
		    for(int i=0;i<list.size();i++) //0,1,2 
		    {
		    	
		   String s= list.get(i); //get the address stored in respective index
		   
		   driver.switchTo().window(s); //switch focus to tab as per adress we have pass
		   
		   String url =driver.getCurrentUrl();// to verify switched we have retrive url page
		   
		   System.out.println("index value"+i +" || "+"Url is" +url+ " ||" + "address"+addr );
		    	
		    }
		    
	
	}

}
