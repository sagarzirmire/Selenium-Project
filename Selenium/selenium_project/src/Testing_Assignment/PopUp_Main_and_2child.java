package Testing_Assignment;

import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PopUp_Main_and_2child {

	public static void main(String[] args) throws InterruptedException {
		

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\sagar\\Downloads\\Selenium Files\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		// main page
		
		driver.get("https://paytm.com/");
		Thread.sleep(3000);
		

		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,300)");
		
		
		WebElement rechargebtn =driver.findElement(By.xpath("//span[text()='Mobile Recharge']"));
		
		Thread.sleep(3000);
	
		rechargebtn.click();

         Set<String> s= driver.getWindowHandles();
         
 
         ArrayList<String> address= new ArrayList<String>(s);
         driver.switchTo().window(address.get(1));
         
   
       //  System.out.println(driver.getTitle());
         
         
         // again switch focus from child to mainpage
         
         driver.switchTo().window(address.get(0));
         
         WebElement fastagbtn =driver.findElement(By.xpath("//span[text()='FASTag Recharge']"));
         Thread.sleep(3000);
         
         fastagbtn.click();
         
        ArrayList<String> address1= new ArrayList<String>(driver.getWindowHandles());
        
        System.out.println(address1);
        
        driver.switchTo().window(address1.get(1));
        
        Thread.sleep(5000);
        
        System.out.println(driver.getTitle());
        
        Thread.sleep(5000);
        
        driver.switchTo().window(address1.get(2));
        
        System.out.println(driver.getTitle());
        
        Thread.sleep(3000);
   
        driver.close();
        
        Thread.sleep(3000);
        
        driver.quit();
	}

}
