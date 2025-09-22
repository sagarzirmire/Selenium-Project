package Testing_Assignment;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PopUp_2 {

	public static void main(String[] args) throws InterruptedException {
		


		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		
		driver.get("https://www.naukri.com/");
		
		Thread.sleep(3000);
		
		// To scroll the webpage 
		
		  JavascriptExecutor js=  (JavascriptExecutor)driver;
		  js.executeScript("window.scrollBy(0,500)");
		  
			
		WebElement remotebtn =driver.findElement(By.xpath("//span[@title='Remote']"));
		
		Thread.sleep(3000);

		 remotebtn.click();
		
         ArrayList<String> list= new ArrayList<String>(driver.getWindowHandles()); 
         
         // switch focus to main page to child window page
         
         driver.switchTo().window(list.get(1));
         
         Thread.sleep(3000);
         
         // To get the title of current webpage 
         
         String s=driver.getTitle();
         
         System.out.println(s);
         
         // again switch focus from first child page to main page
         
         driver.switchTo().window(list.get(0));
         
         
        // click on another tab 
         
         WebElement mncbtn= driver.findElement(By.xpath("//span[text()='MNC']"));
         mncbtn.click();
         
         Thread.sleep(3000);
         
         
         ArrayList<String> list1= new ArrayList<String>(driver.getWindowHandles()); 
         
         System.out.println(list1.size());
         
         //switch focus from main page to second child page
         
         driver.switchTo().window(list1.get(2)); 
         
         Thread.sleep(5000);
         
         String s1 =driver.getTitle();
         System.out.println(s1);
         
         driver.close();
         
         Thread.sleep(2000);
         
         //again switch focus from second child page to main page
         
         driver.switchTo().window(list1.get(0));
         Thread.sleep(5000);
         
         driver.quit();
         
	}

}
