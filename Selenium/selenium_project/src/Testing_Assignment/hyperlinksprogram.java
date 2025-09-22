package Testing_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class hyperlinksprogram {

	public static void main(String[] args) throws InterruptedException {
	
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		// main page
		
		driver.get("https://paytm.com/");
		Thread.sleep(3000);
		
          List<WebElement> list=driver.findElements(By.tagName("a"));
          System.out.println(list.size());
//          
//          for(WebElement w:list) {
//        	  
//        	  System.out.println(w.getAttribute("href"));
//        	  
//          }
//       
          for(int i=0; i<list.size();i++) {
        	  
        	         WebElement w1=list.get(i);
        	         
        	         String link =w1.getAttribute("href");
        	         
        	         System.out.println(link);
         }
          driver.close();
	}

}
